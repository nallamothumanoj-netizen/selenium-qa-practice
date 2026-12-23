package practice.tests;
import java.nio.file.Paths;
import org.testng.Assert;
import org.testng.annotations.Test;
import practice.pages.CheckoutPromoPage;

public class PromoCheckoutTest extends BaseTest {
	@Test(description = "Verify SAVE20 applies 20% to subtotal only and excludes shipping")
    public void verifySave20ExcludesShipping() {
        String mockPageUrl = Paths.get("src/test/resources/mock-checkout.html")
                .toAbsolutePath()
                .toUri()
                .toString();

        CheckoutPromoPage promoPage = new CheckoutPromoPage(driver);
        promoPage.openMockCheckout(mockPageUrl);
        promoPage.applyPromoCode("SAVE20");

        String message = promoPage.getPromoMessage();
        String total = promoPage.getFinalTotal();

        Assert.assertTrue(message.contains("Promo applied"), "Expected promo confirmation message to be visible.");
        Assert.assertEquals(total, "$58.00", "Expected subtotal discount ($48.00) + shipping ($10.00) = $58.00.");
    }
	@Test(description = "Verify invalid promo code keeps original $70.00 total")
    public void verifyInvalidPromoCodeDoesNotDiscount() {
        String mockPageUrl = Paths.get("src/test/resources/mock-checkout.html")
                .toAbsolutePath()
                .toUri()
                .toString();

        CheckoutPromoPage promoPage = new CheckoutPromoPage(driver);
        promoPage.openMockCheckout(mockPageUrl);
        promoPage.applyPromoCode("INVALID");

        String message = promoPage.getPromoMessage();
        String total = promoPage.getFinalTotal();

        Assert.assertTrue(message.toLowerCase().contains("invalid") || message.toLowerCase().contains("ineligible"),
                "Expected rejection message for invalid promo code.");
        Assert.assertEquals(total, "$70.00", "Expected total to remain $70.00 when promo is rejected.");
    }

    @Test(description = "Verify lowercase promo code with surrounding spaces is normalized")
    public void verifyPromoCodeTrimAndCaseNormalization() {
        String mockPageUrl = Paths.get("src/test/resources/mock-checkout.html")
                .toAbsolutePath()
                .toUri()
                .toString();

        CheckoutPromoPage promoPage = new CheckoutPromoPage(driver);
        promoPage.openMockCheckout(mockPageUrl);
        promoPage.applyPromoCode("  save20  ");

        String message = promoPage.getPromoMessage();
        String total = promoPage.getFinalTotal();

        Assert.assertTrue(message.contains("Promo applied"), "Expected promo confirmation after trim/uppercase.");
        Assert.assertEquals(total, "$58.00", "Expected $58.00 total for normalized SAVE20.");
    }
}



