package jp.co.sss.lms.ct.f01_login1;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * 結合テスト ログイン機能①
 * ケース01
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース01 ログイン画面への遷移")
public class Case01 {

	private WebDriverWait wait;

	/** 前処理 */
	@BeforeAll
	static void before() {
		createDriver();
	}

	/** 後処理 */
	@AfterAll
	static void after() {
		closeDriver();
	}

	@Test
	@Order(1)
	@DisplayName("テスト01 トップページURLでアクセス")
	void test01() {
		//連携用

		goTo("http://localhost:8080/lms/");

		wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
		WebElement loginIdElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("loginId")));
		WebElement passwordElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password")));

		assertTrue(loginIdElement.isDisplayed(), "ログインIDの入力欄表示");
		assertTrue(passwordElement.isDisplayed(), "パスワードの入力欄表示");

		getEvidence(new Object() {
		});

	}

}
