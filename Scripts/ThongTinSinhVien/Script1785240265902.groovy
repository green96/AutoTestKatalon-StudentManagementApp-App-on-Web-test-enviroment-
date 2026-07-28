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
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser(null)

WebUI.navigateToUrl('http://localhost:8081/')

WebUI.click(findTestObject('TestThongTinSinhVien/Page_/div_ng nhp'))

WebUI.setText(findTestObject('TestThongTinSinhVien/Page_/input_examplestudent.ctuet.edu.vn'), Email)

WebUI.setText(findTestObject('TestThongTinSinhVien/Page_/input_Password'), Pass)

WebUI.click(findTestObject('TestThongTinSinhVien/Page_/div_'))

WebUI.click(findTestObject('TestThongTinSinhVien/Page_/div_ng nhp_1'))

WebUI.click(findTestObject('TestThongTinSinhVien/Page_/div_C nhn'))

WebUI.click(findTestObject('TestThongTinSinhVien/Page_/div_Thng tin sinh vin'))

def s1 = WebUI.getText(findTestObject('TestThongTinSinhVien/Page_/div_ang hc'))

WebUI.verifyMatch(s1, kq1, false)

def s2 = WebUI.getText(findTestObject('TestThongTinSinhVien/Page_/div_Khai Nhan'))

WebUI.verifyMatch(s2, kq2, false)

