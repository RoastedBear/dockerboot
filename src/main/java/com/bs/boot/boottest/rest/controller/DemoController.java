package com.bs.boot.boottest.rest.controller;

/*
*   RestAPI로 만들기!
* */

import com.bs.boot.boottest.rest.model.dto.DemoDTO;
import com.bs.boot.boottest.rest.model.service.DemoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController//@Controller, @ResponseBody가 같이있는 어노테이션
@RequestMapping("/demos")
@RequiredArgsConstructor
public class DemoController {

    private final DemoService demoService;

    @Operation(summary = "회원전체 조회",description = "저장된 회원정보 전체를 조회하는 기능")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "전체회원조회를 완료"),
            @ApiResponse(responseCode = "404", description = "회원이 없음")
    })
    @GetMapping
    public ResponseEntity<List<DemoDTO>> findByAll(){
        return ResponseEntity.ok().body(demoService.findByAll());
//                CacheControl.maxAge(2, TimeUnit.MINUTES)
//                .cachePrivate()
//        ).body(demoService.findByAll());
    }

    @GetMapping("/{no}")
    public DemoDTO findByNo(@PathVariable("no") Integer no){
        return demoService.findByNo(no);
    }

    @PostMapping
    public ResponseEntity save(@Valid @RequestBody DemoDTO demo, BindingResult bindResult){
        if(bindResult.hasErrors()){
            List<Map<String,String>> responseData =
                    bindResult.getFieldErrors().stream()
                            .map(err-> Map.of("field",err.getField(),"message",err.getDefaultMessage())).toList();
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .body(responseData);
        }
        try{
            demoService.insertDemo(demo);
        }catch(Exception e){
            return ResponseEntity.badRequest().body("저장 실패");
        }
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @PutMapping
    public ResponseEntity update(@RequestBody DemoDTO demo){
        try{
            demoService.updateDemo(demo);
        }catch(Exception e){
            return ResponseEntity.badRequest().body("수정 실패");
        }
        return ResponseEntity.ok().body("수정 성공");
    }

    @DeleteMapping("/{no}")
    public ResponseEntity delete(@RequestBody DemoDTO demo){
        try{
            demoService.deleteDemo(demo.getDevNo());
        }catch(Exception e){
            return ResponseEntity.badRequest().body("삭제 실패");
        }
        return ResponseEntity.noContent().build();
    }

}
