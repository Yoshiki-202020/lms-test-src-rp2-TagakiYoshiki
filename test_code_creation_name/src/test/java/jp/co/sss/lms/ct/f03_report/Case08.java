package jp.co.sss.lms.ct.f03_report;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * 結合テスト レポート機能
 * ケース08
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース08 受講生 レポート修正(週報) 正常系")
public class Case08 {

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
		goTo("http://localhost:8080/lms/");

		assertEquals("ログイン | LMS", webDriver.getTitle());

		getEvidence(new Object() {
		});

	}

	@Test
	@Order(2)
	@DisplayName("テスト02 初回ログイン済みの受講生ユーザーでログイン")
	void test02() {
		webDriver.findElement(By.id("loginId")).sendKeys("StudentAA02");
		webDriver.findElement(By.id("password")).sendKeys("StudentA02");

		getEvidence(new Object() {

		});
		webDriver.findElement(By.className("btn-primary")).click();

		visibilityTimeout(By.cssSelector("li.active"), 5);

		assertEquals("コース詳細 | LMS", webDriver.getTitle());

		getEvidence(new Object() {

		});
	}

	@Test
	@Order(3)
	@DisplayName("テスト03 提出済の研修日の「詳細」ボタンを押下しセクション詳細画面に遷移")
	void test03() {

		WebElement detailsubmit = webDriver.findElement(By.xpath("//tr[.//span[text()='提出済み']]//input[@value='詳細']"));
		detailsubmit.click();

		visibilityTimeout(By.tagName("h2"), 20);

		assertEquals("セクション詳細 | LMS", webDriver.getTitle());

		getEvidence(new Object() {

		});
	}

	@Test
	@Order(4)
	@DisplayName("テスト04 「確認する」ボタンを押下しレポート登録画面に遷移")
	void test04() {
		visibilityTimeout(By.cssSelector("input[value='提出済み日報【デモ】を確認する']"), 5);
		webDriver.findElement(By.cssSelector("input[value='提出済み日報【デモ】を確認する']")).click();

		visibilityTimeout(By.xpath("//h2[contains(.,'日報【デモ】')]"), 20);

		assertEquals("レポート登録 | LMS", webDriver.getTitle());

		getEvidence(new Object() {

		});

	}

	@Test
	@Order(5)
	@DisplayName("テスト05 報告内容を修正して「提出する」ボタンを押下しセクション詳細画面に遷移")
	void test05() {
		webDriver.findElement(By.id("content_0")).clear();
		webDriver.findElement(By.cssSelector("textarea")).sendKeys("演習Case08修正");

		getEvidence(new Object() {

		});

		webDriver.findElement(By.xpath("//button[text()='提出する']")).click();

		visibilityTimeout(By.tagName("h2"), 20);

		assertTrue(webDriver.findElement(By.xpath("//input[contains(@value,'提出済み') and contains(@value,'を確認する')]"))
				.isDisplayed());

		getEvidence(new Object() {

		});
	}

	@Test
	@Order(6)
	@DisplayName("テスト06 上部メニューの「ようこそ○○さん」リンクからユーザー詳細画面に遷移")
	void test06() {
		webDriver.findElement(By.partialLinkText("ようこそ")).click();

		assertEquals("ユーザー詳細", webDriver.getTitle());

		getEvidence(new Object() {

		});
	}

	@Test
	@Order(7)
	@DisplayName("テスト07 該当レポートの「詳細」ボタンを押下しレポート詳細画面で修正内容が反映される")
	void test07() {

		scrollTo("100");

		webDriver.findElement(By.cssSelector("form[action*='/report/detail'] input[value='詳細']")).click();

		visibilityTimeout(By.cssSelector("table.table-hover"), 5);
		assertEquals("レポート詳細 | LMS", webDriver.getTitle());

		List<WebElement> reviewTestList = webDriver.findElements(By.cssSelector("table.table-hover"));

		WebElement report = reviewTestList.get(reviewTestList.size() - 1);
		WebElement text = report.findElement(By.cssSelector("tr:nth-child(1) td"));

		assertEquals("演習Case08修正", text.getText());

		getEvidence(new Object() {

		});

	}

}
