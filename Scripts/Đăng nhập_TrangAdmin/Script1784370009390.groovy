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

WebUI.click(findTestObject('TestCaseDangNhapAdmin/Page_/div_ng nhp'))

WebUI.setText(findTestObject('TestCaseDangNhapAdmin/Page_/input_examplestudent.ctuet.edu.vn'), Email)

WebUI.setText(findTestObject('TestCaseDangNhapAdmin/Page_/input_Password'), Pass)

WebUI.click(findTestObject('TestCaseDangNhapAdmin/Page_/div__1'))

WebUI.click(findTestObject('TestCaseDangNhapAdmin/Page_/div_ng nhp_1'))

def s

/*
Tắt Self-Healing
Nếu bạn muốn khi không tìm thấy element thì trả lỗi để vào catch:
Project → Settings → Self-Healing → Disable
*/
try {
    s = WebUI.getText(findTestObject('TestCaseDangNhapAdmin/Page_/div_TRN DUY HNG - ADMIN'))
}
catch (Exception e) {
    s = 'null'
} //Nếu không getText được ==> Chưa Chuyển Trang ==>Login Không Thành Công ==> s = "null"

WebUI.verifyMatch(s, kq, false)

