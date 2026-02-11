package org.example.bishe.controller;

import com.google.code.kaptcha.impl.DefaultKaptcha;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.bishe.exception.BussinessException;
import org.example.bishe.response.R;
import org.example.bishe.response.ResponseCode;
import org.example.bishe.util.CaptchCache;
import org.example.bishe.util.Captcha;
import org.example.bishe.util.UploadFile;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.UUID;

@RestController

public class CommonController {
    @Resource
    private DefaultKaptcha defaultKaptcha;// 验证码生成器 验证码
    @Resource
    private CaptchCache captchCache;// 验证码缓存 验证码缓存
    @CrossOrigin
    // 获取验证码
    @GetMapping("/common/getCaptcha")// 获取验证码
    public R <Captcha>getCaptcha() {
        String captchText = defaultKaptcha.createText();//生成验证码文本
        BufferedImage Image = defaultKaptcha.createImage(captchText);// 获取验证码图片
        String base64Code="";// 将图片转为base64
        ByteArrayOutputStream os = new ByteArrayOutputStream();// 字节数组输出流
        try {
            ImageIO.write(Image, "jpg", os);
            base64Code = Base64.getEncoder().encodeToString(os.toByteArray());

        } catch (IOException e) {
            throw new BussinessException(ResponseCode.CREATE_CAPTCHA_ERROR);
        }
        Captcha captcha = new Captcha();// 封装验证码
        captcha.setCaptchaImage("data:image/png;base64,"+base64Code);// 图片base64 验证码图片
        String captchid = UUID.randomUUID().toString().replace("-", "");
        captcha.setCaptchaId(captchid);
        captchCache.stroeCaptcha(captchid, captchText);

        return R.data(captcha);
    }

}
