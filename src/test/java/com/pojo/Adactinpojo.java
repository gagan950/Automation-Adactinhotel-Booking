package com.pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ama.Baseclass;

public class Adactinpojo extends Baseclass{
	 public Adactinpojo() {
		
		 PageFactory.initElements(driver, this);

	}
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="username"),
		 @FindBy(xpath="//input[@name='username']")
		 
	 }) private WebElement User;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="password"),
		 @FindBy(name="password"),
		 @FindBy(xpath="//input[@type='password']")
	 }) private WebElement Pass;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="login"),
		 @FindBy(name="login")
		 
	 })private WebElement Login;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="location"),
		 @FindBy(name="location")
		 
	 })private WebElement Locate;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="hotels"),
		 @FindBy(name="hotels")
		 
	 })private WebElement Hotels;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="room_type"),
		 @FindBy(name="room_type")
		 
	 })private WebElement Room;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="room_nos"),
		 @FindBy(name="room_nos")
		 
	 })private WebElement Numberofrooms;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="datepick_in"),
		 @FindBy(name="datepick_in"),
		 @FindBy(xpath="//input[@value='06/08/2025']")

	 })private WebElement Checkin;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="datepick_out"),
		 @FindBy(name="datepick_out"),
		 @FindBy(xpath="//input[@value='07/08/2025']")

	 })private WebElement Checkout;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="adult_room"),
		 @FindBy(name="adult_room")
		 
	 })private WebElement Adultper;
	 
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="child_room"),
		 @FindBy(name="child_room")
		 
	 })private WebElement childernper;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="Submit"),
		 @FindBy(name="Submit"),
		 @FindBy(xpath="//input[@value='Search']")

	 })private WebElement Search;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="radiobutton_0"),
		 @FindBy(name="radiobutton_0"),
		 @FindBy(xpath="//input[@type='radio']")

	 })private WebElement Radio;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="continue"),
		 @FindBy(name="continue"),
		 @FindBy(xpath="//input[@value='Continue']")

	 })private WebElement Continue;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="first_name"),
		 @FindBy(name="first_name")

	 })private WebElement Firstname;
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="last_name"),
		 @FindBy(name="last_name")

	 })private WebElement Lastname;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="address"),
		 @FindBy(name="address"),
		 @FindBy(xpath="//input[@class='address']")

	 })private WebElement Address;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="cc_num"),
		 @FindBy(name="cc_num"),
		 @FindBy(xpath="//input[@class='reg_input']")

	 })private WebElement Creditcardno;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="cc_type"),
		 @FindBy(name="cc_type"),

	 })private WebElement Creditcardtype;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="cc_exp_month"),
		 @FindBy(name="cc_exp_month")

	 })private WebElement Expirymonth;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="cc_exp_year"),
		 @FindBy(name="cc_exp_year"),

	 })private WebElement Expiryyear;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="cc_cvv"),
		 @FindBy(name="cc_cvv")

	 })private WebElement Cvv;
	 
	 @CacheLookup
	 @FindAll({
		 @FindBy(id="book_now"),
		 @FindBy(name="book_now")

	 })private WebElement Booknow;
	 
	 @CacheLookup
	 @FindAll({
		// @FindBy(id="order_no"),
		// @FindBy(name="order_no"),
		 @FindBy(xpath="//input[@value='8Q3M7TEJP0']")

	 })private WebElement Orderno;

	 public WebElement getUser() {
		 return User;
	 }

	 public WebElement getPass() {
		 return Pass;
	 }

	 public WebElement getLogin() {
		 return Login;
	 }

	 public WebElement getLocate() {
		 return Locate;
	 }

	 public WebElement getHotels() {
		 return Hotels;
	 }

	 public WebElement getRoom() {
		 return Room;
	 }

	 public WebElement getNumberofrooms() {
		 return Numberofrooms;
	 }

	 public WebElement getCheckin() {
		 return Checkin;
	 }

	 public WebElement getCheckout() {
		 return Checkout;
	 }

	 public WebElement getAdultper() {
		 return Adultper;
	 }

	 public WebElement getChildernper() {
		 return childernper;
	 }

	 public WebElement getSearch() {
		 return Search;
	 }

	 public WebElement getRadio() {
		 return Radio;
	 }

	 public WebElement getContinue() {
		 return Continue;
	 }

	 public WebElement getFirstname() {
		 return Firstname;
	 }

	 public WebElement getLastname() {
		 return Lastname;
	 }

	 public WebElement getAddress() {
		 return Address;
	 }

	 public WebElement getCreditcardno() {
		 return Creditcardno;
	 }

	 public WebElement getCreditcardtype() {
		 return Creditcardtype;
	 }

	 public WebElement getExpirymonth() {
		 return Expirymonth;
	 }

	 public WebElement getExpiryyear() {
		 return Expiryyear;
	 }

	 public WebElement getCvv() {
		 return Cvv;
	 }

	 public WebElement getBooknow() {
		 return Booknow;
	 }

	 public WebElement getOrderno() {
		 return Orderno;
	 }	 
	 
}

