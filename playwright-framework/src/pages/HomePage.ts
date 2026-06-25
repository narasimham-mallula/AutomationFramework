import { PWBasePage } from "./PWBasePage";
import { Locator,Page } from "@playwright/test";
import {LoginPage } from "./LoginPage";


export class HomePage extends PWBasePage{
    
    private myAccountDropDown : Locator;
    private loginLink : Locator;

    constructor(page : Page){
        super(page);
        this.myAccountDropDown = page.locator("//a[@title='My Account']");
        this.loginLink = page.getByText("Login");
    }
    async navigateToLoginPage(): Promise<LoginPage>{
        await this.myAccountDropDown.click();
        await this.loginLink.click();
        return new LoginPage(this.page);
    }
}