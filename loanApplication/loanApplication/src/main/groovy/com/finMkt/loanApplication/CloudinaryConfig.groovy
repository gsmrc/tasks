package com.finMkt.loanApplication

import com.cloudinary.Cloudinary
import com.cloudinary.utils.ObjectUtils
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "ddh9ao03k",
                "api_key", "789979176683325",
                "api_secret", "nCP3XXI9FLiHppZGwEyAUTWCPMI",
                "secure", true
        ));
    }
}