package org.example;

import jdk.jshell.spi.ExecutionControl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void Login()throws InterruptedException {
        //        B1: Mo trinh duyet Chrome
        WebDriver driver = new ChromeDriver();
//        B2: Phong to cua so trinh duyet
        driver.manage().window().maximize();
//        B3: Mo trang web
        driver.get("https://demo5.cybersoft.edu.vn/");
//        Vi selenium chay nhanh nen muon dung de xem ket qua
        Thread.sleep(3000);
//        B4: tim icon avatar
//
//        <img class="h-10" src="https://cdn-icons-png.flaticon.com/512/6596/6596121.png">
//        tu code HTML => lay duoc dia chi the thong qua element
//        Dung By de luu truc dia chi the HTML (img)
        Thread.sleep(3000);
        By avatar = By.xpath("//img[@src=\"https://cdn-icons-png.flaticon.com/512/6596/6596121.png\"]");
//        By avatar = By.xpath("//img[@class='h-10']");
//        Can co doi tuong de tim the tren html dua vao dia chi
        WebElement avatarEle = driver.findElement(avatar);
        avatarEle.click();

//        Tim nut dang nhap va click vao
//        <button class="block text-center px-5 w-full rounded py-2 text-sm text-gray-700 hover:bg-gray-300 ">Đăng nhập</button>
//        LUU Y: KHONG NEN COPY TOAN BO CODE CSS VI NO RAT DE BI THAY DOI
//        GIAI PHAP: TIM THEO TEXT (NOI DUNG)
        Thread.sleep(3000);
        By loginmenu = By.xpath("//button[text()=\"Đăng nhập\"]");
        WebElement loginEle = driver.findElement(loginmenu);
        loginEle.click();
        Thread.sleep(2000);
//       tim iput email, input matkhau, button Dang nhap
//        <input type="text" id="email" name="email" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-2.5 " placeholder="Vui lòng nhập tài khoản" value="">
        By emailinput = By.id("email");
        WebElement emailELe = driver.findElement(emailinput);
        emailELe.sendKeys("admin@gmail.com");
//        <input type="password" id="password" name="password" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-2.5 " placeholder="Vui lòng nhập mật khẩu" value="">
        By passwordInput = By.id("password");
        WebElement passwordEle = driver.findElement(passwordInput);
        passwordEle.sendKeys("123456");
//        <button type="submit" class="py-2 px-5 bg-black ml-5 text-white rounded-md hover:bg-opacity-70 duration-500">Đăng nhập</button>
        By loginbtn = By.xpath("//button [@type= \"submit\"] ");
        WebElement loginBtnEle = driver.findElement(loginbtn);
        loginBtnEle.click();
        Thread.sleep(3000);
//        Cuoi cung: tat trinh duyet
        driver.quit();
    }
    public static void Register()throws InterruptedException{
        //        B1: Mo trinh duyet Chrome
        WebDriver driver = new ChromeDriver();
//        B2: Phong to cua so trinh duyet
        driver.manage().window().maximize();
//        B3: Mo trang web
        driver.get("https://demo5.cybersoft.edu.vn/");
//        Vi selenium chay nhanh nen muon dung de xem ket qua

        Thread.sleep(3000);
        By avatar = By.xpath("//img[@src=\"https://cdn-icons-png.flaticon.com/512/6596/6596121.png\"]");
//        By avatar = By.xpath("//img[@class='h-10']");
//        Can co doi tuong de tim the tren html dua vao dia chi
        WebElement avatarEle = driver.findElement(avatar);
        avatarEle.click();
        Thread.sleep(2000);
//        Tim button dang ki
//        <button class="block text-center px-5 w-full rounded py-2 text-sm text-gray-700 hover:bg-gray-300 ">Đăng ký</button>
        By registerbtn = By.xpath("//button [text()= \"Đăng ký\"]");
        WebElement registerBtnEle = driver.findElement(registerbtn);
        registerBtnEle.click();
//        Dien ten vao o name
//        <input name="name" placeholder="Điền tên vào đây..." id="name" class="ant-input css-zl9ks2 ant-input-outlined ant-input-status-error p-2"
//        type="text" value="" aria-describedby="name_help">
        By InputName = By.id("name");
        WebElement InputNameEle = driver.findElement(InputName);
        InputNameEle.sendKeys("bao han");
        Thread.sleep(2000);
//   Dien
//        Dong web
        driver.quit();
    }
    public static void main(String[] args) throws InterruptedException {
//       Login();
        Register();
    }
}