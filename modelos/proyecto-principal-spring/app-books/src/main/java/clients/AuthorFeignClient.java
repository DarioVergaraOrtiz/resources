package clients;

import dtos.AuthorDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "app-authors")
public interface AuthorFeignClient {

    @GetMapping("/authors/{id}")
    AuthorDto getById(@PathVariable("id") Long id);
}
