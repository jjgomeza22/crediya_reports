package co.com.crediya.api;

import co.com.crediya.model.report.Report;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/reports",
                    produces = MediaType.APPLICATION_OCTET_STREAM_VALUE,
                    method = RequestMethod.GET,
                    beanClass = Handler.class,
                    beanMethod = "generateReports",
                    operation = @Operation(
                            operationId = "generateReports",
                            summary = "Generate a report",
                            description = "Generates a report based on the specified metric.",
                            tags = {"Reports"},
                            parameters = {
                                    @Parameter(
                                            in = ParameterIn.QUERY,
                                            name = "metric",
                                            description = "The metric to generate the report (e.g., total_aprobados, monto_total). The default value is total_aprobados if not provided.",
                                            schema = @Schema(type = "string", defaultValue = "total_aprobados")
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "OK: The report has been generated successfully.",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = Report.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Not Found: metrics not found.",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    examples = @ExampleObject(
                                                            value = """
                                                                        {
                                                                            "type": "about:blank",
                                                                            "title": "Metric not found",
                                                                            "status": 404,
                                                                            "detail": "Metric ['monto_totala'] not found",
                                                                            "instance": "/reports"
                                                                        }
                                                                    """
                                                    )
                                            )
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route()
                .GET("/health-check", r -> handler.healthCheck())
                .GET("/reports", handler::generateReports)
                .build();
    }
}
