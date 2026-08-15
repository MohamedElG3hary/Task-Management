package org.mohamed.taskmanagement.Controller;

import lombok.extern.slf4j.Slf4j;
import org.mohamed.taskmanagement.DTO.ErrorDto;
import org.mohamed.taskmanagement.Expection.ProjectNotFoundException;
import org.mohamed.taskmanagement.Expection.TaskNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class GlobalExceptionHandler {


    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ErrorDto> handleTaskNotFoundException(
            TaskNotFoundException ex
    ){

        log.error("Caught TaskNotFoundException ",ex);

        ErrorDto errorDto = new ErrorDto();

        errorDto.setError("Task not found");


        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);


    }

    @ExceptionHandler(ProjectNotFoundException.class)
    public ResponseEntity<ErrorDto> handleProjectNotFoundException(ProjectNotFoundException ex){

        log.error("Caught ProjectNotFoundException ",ex);

        ErrorDto errorDto = new ErrorDto();

        errorDto.setError("Project not found");


        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);


    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleException(Exception ex){

        log.error("Caught Exception ",ex);

        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("An unknown occurred");

        return new ResponseEntity<>(errorDto , HttpStatus.INTERNAL_SERVER_ERROR) ;

    }




}
