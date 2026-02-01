import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import org.openqa.selenium.WebDriver as WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('https://www.ditusi.co.id/')

WebUI.navigateToUrl('https://www.ditusi.co.id/mobile-legends')

WebUI.delay(1)

WebUI.click(findTestObject('transaction2/Page_Top Up Diamond MLBB Mobile Legends - Banyak Promo  Diskon/input_RM. 0.84_itemProduct01k35pvpp47rzknx311knaw30k'))

WebUI.click(findTestObject('transaction2/Page_Top Up Diamond MLBB Mobile Legends - Banyak Promo  Diskon/button_Qris'))

WebUI.setText(findTestObject('transaction2/Page_Top Up Diamond MLBB Mobile Legends - Banyak Promo  Diskon/masukkan user id'), 
    '328910446')

WebUI.setText(findTestObject('transaction2/Page_Top Up Diamond MLBB Mobile Legends - Banyak Promo  Diskon/zona id'), '')

WebUI.setText(findTestObject('transaction2/Page_Top Up Diamond MLBB Mobile Legends - Banyak Promo  Diskon/email'), 'abcde@gmail.com')

WebUI.setText(findTestObject('transaction2/Page_Top Up Diamond MLBB Mobile Legends - Banyak Promo  Diskon/notel'), '81321079954')

WebUI.click(findTestObject('transaction2/Page_Top Up Diamond MLBB Mobile Legends - Banyak Promo  Diskon/execute'))

WebUI.waitForElementVisible(findTestObject('negative case allert/Page_Top Up Diamond MLBB Mobile Legends - Banyak Promo  Diskon/div_Pastikan ID Game dan Zone sudah benarOKNoCancel'), 
    0)

WebUI.closeBrowser()

