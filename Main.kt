//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

fun main() {
    print(equacao(2, 7))
    print(" Newtons")
}

fun equacao(m: Int, a: Int): Int{
    return m * a
}

// Passo a passo:

// - Primeiro criei a função main e coloquei o print vazio;
// - Depois criei a função equação, que recebe a massa como inteiro e a aceleração como inteiro também e coloquei que retorna só
//   inteiro;
// - Dentro da função retornei a massa multiplicada pela aceleração;
// - Após chamei a função equação que criei e coloquei os valores de massa e aceleração;
// E por fim coloquei um print com a palavra Newtons, que aparece na mesma linha do print da equação.