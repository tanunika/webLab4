package backend.controller;

import backend.DTO.PointRequest;
import backend.DTO.PointResponse;
import backend.DTO.ResultDTO;
import backend.domain.Results;
import backend.domain.Users;
import backend.repositories.ResultsRepository;
import backend.repositories.UserRepository;
import backend.service.CheckPoint;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;
import io.micronaut.security.annotation.Secured;
import io.micronaut.security.rules.SecurityRule;
import jakarta.inject.Inject;

import java.security.Principal;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller("/api/points")
@Secured(SecurityRule.IS_AUTHENTICATED)
public class PointsController {

    @Inject
    private CheckPoint checkPointService;

    @Inject
    private ResultsRepository resultsRepository;

    @Inject
    private UserRepository userRepository;

    @Post("/check")
    public HttpResponse<?> checkPoint(@Body PointRequest request, Principal principal) {
        try {
            String username = principal.getName();
            Optional<Users> usersOptional = userRepository.findByUsername(username);
            if (usersOptional.isEmpty()) {
                return HttpResponse.unauthorized();
            }
            Double x = request.getX();
            Double y = request.getY();
            Double r = request.getR();


            long startTime = System.nanoTime();
            Boolean isHit = checkPointService.checkPoint(x, y, r);
            long endTime = System.nanoTime();
            long execTime = endTime - startTime;
            int execTimeMs = (int) (execTime / 1000000);
            Users user = usersOptional.get();
            Results result = new Results(x, y, r, isHit, Timestamp.from(Instant.now()), execTimeMs, user);

            resultsRepository.save(result);

            PointResponse response = new PointResponse();
            response.setX(x);
            response.setY(y);
            response.setR(r);
            response.setCheckPoint(isHit);
            response.setTimeCheck(result.getTimeCheck());
            response.setExecTime(execTime);
            return HttpResponse.ok(response);

        } catch (Exception e) {
            return HttpResponse.serverError("error check point " + e.getMessage());
        }
    }

    @Get("/history")
    public HttpResponse<?> getHistory(Principal principal) {
        try {
            String username = principal.getName();
            Optional<Users> usersOptional = userRepository.findByUsername(username);
            if (usersOptional.isEmpty()) {
                return HttpResponse.unauthorized();
            }
            Users user = usersOptional.get();
            List<Results> results = resultsRepository.findByUserOrderByTimeCheckDesc(user);
            List<ResultDTO> history = new ArrayList<>();
            for (Results result : results) {
                ResultDTO dto = new ResultDTO();
                dto.setId(result.getId());
                dto.setX(result.getX());
                dto.setY(result.getY());
                dto.setR(result.getR());
                dto.setCheckPoint(result.getHit());
                dto.setTimeCheck(result.getTimeCheck());
                dto.setExecTime(result.getExecTime().longValue());
                history.add(dto);
            }
            return HttpResponse.ok(history);
        } catch (Exception e) {
            return HttpResponse.serverError("history error " + e.getMessage());
        }
    }

    @Delete("/clear")
    public HttpResponse<?> deleteHistory(Principal principal) {
        try {
            String username = principal.getName();
            Optional<Users> usersOptional = userRepository.findByUsername(username);
            if (usersOptional.isEmpty()) {
                return HttpResponse.unauthorized();
            }
            Users user = usersOptional.get();
            resultsRepository.deleteByUser(user);
            return HttpResponse.ok("deleted");
        } catch (Exception e) {
            return HttpResponse.serverError("error " + e.getMessage());
        }
    }
}
