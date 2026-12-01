package ru.education.springmvc;

import java.time.OffsetDateTime;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    /** Возвращает имя и учебную группу. */
    @GetMapping(value = "/about", produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
    public String about() {
        return "Шабанов Григорий Дмитриевич, группа РИЗ-250938у";
    }

    /** Возвращает текущее время сервера в формате ISO 8601. */
    @GetMapping(value = "/time", produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
    public String time() {
        return OffsetDateTime.now().toString();
    }

    /** Вариант 2 (26 % 4 = 2): строка в верхнем регистре. */
    @GetMapping(value = "/uppercase", produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
    public String uppercase(@RequestParam(name = "text") String text) {
        return text.toUpperCase();
    }
}
