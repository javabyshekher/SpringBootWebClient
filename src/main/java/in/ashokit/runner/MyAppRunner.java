package in.ashokit.runner;

import in.ashokit.model.Employee;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class MyAppRunner implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) throws Exception {
        WebClient client = WebClient.create("http://localhost:8082");
        /*
        Mono<Employee> mono = client.get()
                .uri("/api/employee/102")
                .header("Accept", "application/json")
                .retrieve()
                .bodyToMono(Employee.class);

        mono.subscribe(System.out::println);

         */

        Mono<Employee> mono = client.post()
                .uri("/api/save")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .bodyValue(new Employee(111, "Fedrick", 6000.0))
                .retrieve()
                .bodyToMono(Employee.class);
        mono.subscribe(System.out::println);

    }
}
