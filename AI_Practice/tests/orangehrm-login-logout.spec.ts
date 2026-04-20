import { test, expect } from '@playwright/test';
import { LoginPage } from '../pages/LoginPage';
import { DashboardPage } from '../pages/DashboardPage';
import path from 'path';

const SCREENSHOT_DIR = path.resolve(__dirname, '../../screenshots');

test.describe('OrangeHRM Login and Logout Flow', () => {
  let loginPage: LoginPage;
  let dashboardPage: DashboardPage;

  test.beforeEach(async ({ page }) => {
    loginPage = new LoginPage(page);
    dashboardPage = new DashboardPage(page);
    await loginPage.goto();
  });

  test('should login and logout successfully', async ({ page }, testInfo) => {
    // Login
    await loginPage.login('Admin', 'admin123');
    await expect(dashboardPage.profileMenu).toBeVisible({ timeout: 10000 });
    await page.screenshot({ path: `${SCREENSHOT_DIR}/login-success.png`, fullPage: true });

    // Validate page title
    const title = await dashboardPage.getPageTitle();
    expect(title).toContain('OrangeHRM');

    // Open profile menu and logout
    await dashboardPage.openProfileMenu();
    await expect(dashboardPage.logoutLink).toBeVisible();
    await dashboardPage.clickLogout();

    // Verify login panel is visible again
    await expect(loginPage.loginPanel).toBeVisible({ timeout: 10000 });
    await page.screenshot({ path: `${SCREENSHOT_DIR}/logout-success.png`, fullPage: true });
  });

  test.afterEach(async ({ page }, testInfo) => {
    if (testInfo.status !== testInfo.expectedStatus) {
      await page.screenshot({ path: `${SCREENSHOT_DIR}/failure-${testInfo.title.replace(/\s+/g, '_')}.png`, fullPage: true });
    }
  });
});
