package ar.edu.itba.eda.trees.expression;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExpTreeTest {

    // Guardo el System.in real para devolverlo despues de cada test
    private final InputStream originalIn = System.in;

    @AfterEach
    void restoreSystemIn() {
        System.setIn(originalIn);
    }

    // Simula que el usuario escribe la linea por teclado y construye el arbol
    private ExpTree build(String line) {
        System.setIn(new ByteArrayInputStream((line + "\n").getBytes()));
        return new ExpTree();
    }

    // Igual que build, pero le pasa los valores de las variables al constructor
    private ExpTree buildWith(String line, Map<String, Double> variables) {
        System.setIn(new ByteArrayInputStream((line + "\n").getBytes()));
        return new ExpTree(variables);
    }

    // Ejecuta el codigo y devuelve lo que imprimio en System.out (sin espacios sobrantes)
    private String capture(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return buffer.toString().trim();
    }

    // ---------- Expresiones validas: se construyen sin lanzar excepcion ----------

    @Test
    void ej1_1_dosSubexpresionesConNegativos() {
        assertDoesNotThrow(() -> build("( ( 2 + 3.5 ) * ( -5 / -1 ) )"));
    }

    @Test
    void ej1_3_constanteNegativaALaDerecha() {
        assertDoesNotThrow(() -> build("( ( 2 + 3.5 ) * -10 )"));
    }

    @Test
    void unaConstanteSolaEsValida() {
        assertDoesNotThrow(() -> build("7"));
    }

    // ---------- Expresiones invalidas: lanzan excepcion ----------

    @Test
    void ej1_2_parentesisDeMas() {
        assertThrows(OperandException.class, () -> build("( ( 2 + 3 ) )"));
    }

    @Test
    void faltaElParentesisQueCierra() {
        assertThrows(IncorrectParenthesisException.class, () -> build("( 2 + 3"));
    }

    @Test
    void sobranTokensAlFinal() {
        assertThrows(RuntimeException.class, () -> build("( 2 + 3 ) 4"));
    }

    @Test
    void sinEspaciosEsUnSoloToken() {
        assertThrows(OperandException.class, () -> build("((5+3))"));
    }

    // ---------- Recorridos (ejercicio 3) ----------
    // El arbol se arma antes de capturar la salida, porque el constructor
    // imprime el cartel "Introduzca la expresion...".

    @Test
    void ej3_preorderDelCasoDeUso() {
        ExpTree tree = build("( ( 2 + 3.5 ) * -10 )");
        assertEquals("* + 2 3.5 -10", capture(tree::preorder));
    }

    @Test
    void ej3_postorderDelCasoDeUso() {
        ExpTree tree = build("( ( 2 + 3.5 ) * -10 )");
        assertEquals("2 3.5 + -10 *", capture(tree::postorder));
    }

    @Test
    void ej3_inorderDelCasoDeUsoLlevaParentesis() {
        ExpTree tree = build("( ( 2 + 3.5 ) * -10 )");
        assertEquals("( ( 2 + 3.5 ) * -10 )", capture(tree::inorder));
    }

    @Test
    void recorridosConDosSubexpresiones() {
        ExpTree tree = build("( ( 2 + 3.5 ) * ( -5 / -1 ) )");
        assertEquals("* + 2 3.5 / -5 -1", capture(tree::preorder));
        assertEquals("2 3.5 + -5 -1 / *", capture(tree::postorder));
        assertEquals("( ( 2 + 3.5 ) * ( -5 / -1 ) )", capture(tree::inorder));
    }

    @Test
    void recorridosDeUnaConstanteSola() {
        ExpTree tree = build("7");
        assertEquals("7", capture(tree::preorder));
        assertEquals("7", capture(tree::postorder));
        assertEquals("7", capture(tree::inorder));
    }

    // ---------- Evaluacion (ejercicio 4) ----------
    // assertEquals con double necesita un margen (delta): 5 - 10.2 no da
    // exactamente -5.2 por como se representan los decimales en binario.
    private static final double DELTA = 1e-9;

    @Test
    void ej4_casoDeUsoDaMenos55() {
        assertEquals(-55.0, build("( ( 2 + 3.5 ) * -10 )").eval(), DELTA);
    }

    @Test
    void evalConDosSubexpresiones() {
        assertEquals(27.5, build("( ( 2 + 3.5 ) * ( -5 / -1 ) )").eval(), DELTA);
    }

    @Test
    void evalDeLaExpresionDelSeguimiento() {
        assertEquals(-17.6, build("( ( 3 * ( 5 - 10.2 ) ) - 2 )").eval(), DELTA);
    }

    @Test
    void evalDeUnaConstanteSola() {
        assertEquals(7.0, build("7").eval(), DELTA);
        assertEquals(-3.5, build("-3.5").eval(), DELTA);
    }

    @Test
    void evalDeCadaOperador() {
        assertEquals(5.0, build("( 2 + 3 )").eval(), DELTA);
        assertEquals(5.0, build("( 8 - 3 )").eval(), DELTA);
        assertEquals(12.0, build("( 3 * 4 )").eval(), DELTA);
        assertEquals(1.5, build("( 6 / 4 )").eval(), DELTA);
        assertEquals(1024.0, build("( 2 ^ 10 )").eval(), DELTA);
    }

    @Test
    void evalRespetaLaAgrupacionDeLosParentesis() {
        // el orden lo dan los parentesis, no una precedencia de operadores
        assertEquals(512.0, build("( 2 ^ ( 3 ^ 2 ) )").eval(), DELTA);
        assertEquals(64.0, build("( ( 2 ^ 3 ) ^ 2 )").eval(), DELTA);
        assertEquals(20.0, build("( ( 2 + 3 ) * 4 )").eval(), DELTA);
        assertEquals(14.0, build("( 2 + ( 3 * 4 ) )").eval(), DELTA);
    }

    // ---------- Variables (ejercicio 5) ----------

    @Test
    void ej5_unaVariableTomaElValorDelMapa() {
        assertEquals(3.0, buildWith("( x + 1 )", Map.of("x", 2.0)).eval(), DELTA);
    }

    @Test
    void ej5_variasVariables() {
        ExpTree tree = buildWith("( ( a * b ) - c )", Map.of("a", 3.0, "b", 4.0, "c", 5.0));
        assertEquals(7.0, tree.eval(), DELTA);
    }

    @Test
    void ej5_laMismaVariableEnDosLugares() {
        assertEquals(25.0, buildWith("( x * x )", Map.of("x", 5.0)).eval(), DELTA);
    }

    @Test
    void ej5_variableSola() {
        assertEquals(4.0, buildWith("x", Map.of("x", 4.0)).eval(), DELTA);
    }

    @Test
    void ej5_valoresNegativosYDecimales() {
        assertEquals(-1.5, buildWith("( x / y )", Map.of("x", -3.0, "y", 2.0)).eval(), DELTA);
    }

    @Test
    void ej5_nombresConDigitosYGuionBajo() {
        ExpTree tree = buildWith("( precio_1 * cant2 )", Map.of("precio_1", 2.5, "cant2", 4.0));
        assertEquals(10.0, tree.eval(), DELTA);
    }

    @Test
    void ej5_variableSinValorSeConstruyePeroNoSePuedeEvaluar() {
        ExpTree tree = build("( x + 1 )");
        assertThrows(IllegalArgumentException.class, tree::eval);
    }

    @Test
    void ej5_faltaElValorDeUnaDeLasVariables() {
        ExpTree tree = buildWith("( x + y )", Map.of("x", 1.0));
        assertThrows(IllegalArgumentException.class, tree::eval);
    }

    @Test
    void ej5_unNombreQueEmpiezaConDigitoNoEsVariable() {
        assertThrows(OperandException.class, () -> build("( 2x + 1 )"));
    }

    @Test
    void ej5_losRecorridosMuestranElNombreDeLaVariable() {
        ExpTree tree = build("( x + ( y * 2 ) )");
        assertEquals("+ x * y 2", capture(tree::preorder));
        assertEquals("x y 2 * +", capture(tree::postorder));
        assertEquals("( x + ( y * 2 ) )", capture(tree::inorder));
    }

    @Test
    void ej5_cambiarElMapaDespuesNoAfectaAlArbol() {
        Map<String, Double> valores = new HashMap<>();
        valores.put("x", 2.0);
        ExpTree tree = buildWith("( x + 1 )", valores);
        valores.put("x", 100.0);
        assertEquals(3.0, tree.eval(), DELTA);
    }

    @Test
    void ej5_lasVariablesDeMasEnElMapaSeIgnoran() {
        assertEquals(3.0, buildWith("( x + 1 )", Map.of("x", 2.0, "y", 99.0)).eval(), DELTA);
    }

    @Test
    void ej5_variableElevadaAUnaPotencia() {
        assertEquals(9.0, buildWith("( x ^ 2 )", Map.of("x", -3.0)).eval(), DELTA);
    }
}
