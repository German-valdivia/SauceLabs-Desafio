package tests;

import com.automation.config.BaseTest;
import com.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Validar mensaje de error para usuario bloqueado")
    public void validarLoginUsuarioBloqueado() {

        LoginPage loginPage = new LoginPage();

        loginPage.iniciarSesion(
                "locked_out_user",
                "secret_sauce" );

        Assert.assertTrue(
                loginPage.mensajeErrorEsVisible(),
                "El mensaje de error no apareció en la pantalla" );

        Assert.assertEquals(
                loginPage.obtenerMensajeError(),
                "Sorry, this user has been locked out.",
                "El mensaje mostrado no corresponde al usuario bloqueado");
    }
}
