package com.example.ai.email.revert;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class EmailGeneratorController {

    private final EmailGeneratorService emailGeneratorService;

    @PostMapping("/generate")
    public ResponseEntity<String> getEmailResponse(@RequestBody EmailRequest emailrequest){
        System.out.println("email request............."+emailrequest);
        String response = emailGeneratorService.generateEmailReply(emailrequest);
        System.out.println("response........."+response);
        return ResponseEntity.ok(response);
    }
}
