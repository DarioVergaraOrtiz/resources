package clients;

import dtos.BookDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "app-books")
public interface BookFeignClient {

    @GetMapping("/books/{id}")
    BookDto getById(@PathVariable("id") Long id);
}
