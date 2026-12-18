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
 * ケース02
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース02 受講生 ログイン 認証失敗")
public class Case02 {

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
		//TODO実施

		goTo("http://localhost:8080/lms/");

		wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
		WebElement loginIdElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("loginId")));
		WebElement passwordElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password")));

		assertTrue(loginIdElement.isDisplayed(), "ログインIDの入力欄表示");
		assertTrue(passwordElement.isDisplayed(), "パスワードの入力欄表示");

		getEvidence(new Object() {
		});

	}

	@Test
	@Order(2)
	@DisplayName("テスト02 DBに登録されていないユーザーでログイン")
	void test02() {
		//TODO実施
		webDriver.findElement(By.id("loginId")).sendKeys("StudentAA00");
		webDriver.findElement(By.id("password")).sendKeys("StudentAA00");

		webDriver.findElement(By.className("btn-primary")).click();

		WebElement errorMsg = webDriver.findElement(By.className("error"));
		assertTrue(errorMsg.isDisplayed(), "ログインに失敗しました。");

		getEvidence(new Object() {
		});

	}

}
