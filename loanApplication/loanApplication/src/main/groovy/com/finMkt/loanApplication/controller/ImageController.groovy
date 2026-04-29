package com.finMkt.loanApplication.controller

import com.cloudinary.Cloudinary
import com.cloudinary.utils.ObjectUtils
import com.finMkt.loanApplication.advice.InvalidDataException
import com.finMkt.loanApplication.model.Base
import com.finMkt.loanApplication.repo.BaseRepo
import com.finMkt.loanApplication.utils.ApiResponse
import com.finMkt.loanApplication.utils.CreateResponseEntity
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile
import java.util.Base64

@groovy.util.logging.Slf4j
@RestController
@RequestMapping("/api/images")
class ImageController {

    @Autowired
    BaseRepo baseRepo

    @Autowired
    Cloudinary cloudinary

    @PostMapping("/upload")
    public ResponseEntity<Object> upload(@RequestParam("file") MultipartFile file) {
        log.info("Processing cloud upload")

        if (file == null || file.isEmpty()) {
            throw new InvalidDataException("File is missing or empty!")
        }

        try {
            byte[] array = file.getBytes()
            String base64String = Base64.getEncoder().encodeToString(array)
            String dataUri = "data:" + file.getContentType() + ";base64," + base64String

            Map uploadResult = cloudinary.uploader().upload(dataUri, ObjectUtils.emptyMap())
            String cloudUrl = uploadResult.get("secure_url").toString()

            Base base = new Base()
            base.url = cloudUrl
            Base savedBase = baseRepo.save(base)

            ApiResponse<String> responseObj = new ApiResponse<>()
            responseObj.setData(savedBase.url)
            responseObj.setMessage("Success")
            responseObj.setStatuscode(200)

            return CreateResponseEntity.create(responseObj)

        } catch (Exception e) {
            log.error(e.message)
            throw new InvalidDataException("Upload failed: " + e.message)
        }
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<Object> fetchImageUrl(@PathVariable("id") String id) {
        Base base = baseRepo.findById(id).orElseThrow(() ->
                new InvalidDataException("ID not found: " + id)
        )

        ApiResponse<String> responseObj = new ApiResponse<>()
        responseObj.setData(base.url)
        responseObj.setMessage("URL retrieved")
        responseObj.setStatuscode(200)

        return CreateResponseEntity.create(responseObj)
    }
}