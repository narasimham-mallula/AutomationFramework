import { Browser, BrowserContext, chromium, Page } from '@playwright/test';

export class PlaywrightFactory {

    static browser: Browser;
    static page: Page;

    static async initBrowser(): Promise<Page> {

        this.browser = await chromium.launch({headless: false});

        const context: BrowserContext = await this.browser.newContext();

        this.page = await context.newPage();

        return this.page;
    }

    static async closeBrowser(): Promise<void>{
        this.browser.close();
    }

}