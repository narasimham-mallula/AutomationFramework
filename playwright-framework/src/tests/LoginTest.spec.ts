import { test, expect } from "@playwright/test";
import { HomePage } from "../pages/HomePage";
import { PlaywrightFactory } from "../factory/PlaywrightFactory";
import { FrameWorkConfig } from "../config/FrameworkConfig";


test("Login flow validation", async ({ }) => {

    const page = await PlaywrightFactory.initBrowser();
    await page.goto(FrameWorkConfig.baseURL)

    const homepage = new HomePage(page);

    const loginPage = await homepage.navigateToLoginPage();

    const accountPage = await loginPage.signInAccount(FrameWorkConfig.email, FrameWorkConfig.password);

    const accountLogoutPage = await accountPage.logOutAccount();

    const homepageAfterLogout = await accountLogoutPage.clickOnContinueLogout();

    expect(homepageAfterLogout).not.toBe(null);

    await PlaywrightFactory.closeBrowser();

})