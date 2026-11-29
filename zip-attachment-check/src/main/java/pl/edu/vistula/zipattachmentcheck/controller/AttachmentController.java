package pl.edu.vistula.zipattachmentcheck.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AttachmentController {

    private static final double MAX_SIZE_MB = 25;

    @GetMapping("/")
    public String showForm() {
        return "index";
    }

    @PostMapping("/")
    public String checkFile(@RequestParam String fileName,
                            @RequestParam double fileSize,
                            Model model) {
        String message;
        boolean safe;

        if (fileSize > MAX_SIZE_MB) {
            message = "The file is too large to be sent via email. Please upload it to the cloud and share the link.";
            safe = false;
        } else if (fileName.toLowerCase().contains(".exe")) {
            message = "It may contain a program. The recipient might rightly become suspicious.";
            safe = false;
        } else {
            message = "It is safe to send.";
            safe = true;
        }

        model.addAttribute("fileName", fileName);
        model.addAttribute("fileSize", fileSize);
        model.addAttribute("message", message);
        model.addAttribute("safe", safe);
        return "index";
    }
}