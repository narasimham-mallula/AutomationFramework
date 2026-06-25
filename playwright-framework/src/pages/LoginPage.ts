import { AccountPage } from "./AccountPage";
import { PWBasePage } from "./PWBasePage"
import { Page,Locator } from "@playwright/test";

export class LoginPage extends PWBasePage{
    private emailInput : Locator;
    private PasswordInput : Locator;
    private submitButton : Locator;

    constructor(page:Page){
        super(page);
        this.emailInput = page.getByRole('textbox',{name : 'E-Mail Address'});
        this.PasswordInput = page.getByRole('textbox',{name:'Password'});
        this.submitButton = page.getByRole('button',{name:'Login'});
    }
    async signInAccount(email : string, password : string): Promise<AccountPage>{
        await this.emailInput.fill(email);
        await this.PasswordInput.fill(password);
        await this.submitButton.click();
        return new AccountPage(this.page);
    }
}