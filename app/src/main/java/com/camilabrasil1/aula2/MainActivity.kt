package com.camilabrasil1.aula2

import android.os.Bundle
import androidx.activity.ComponentActivity
import kotlin.math.abs


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //Excercício 1 (criando variáveis)

        var nome: String = "Camila Brasil"
        var idade = 24
        var altura = 1.70

        println("Idade: $idade, Altura: $altura, Nome: $nome")
        calculadora()

        //Exercicio 2 (Null Safety)
        var nomeNulo: String? = "Camila Brasil"
        nomeNulo = null

        val tamanho = nome?.length
        val tam2 = nome?.length ?: 0
//      val tam3 = nome!!.length

        println(tamanho)

        //Exercício 3 (Interpolação)
        println("Meu nome é $nome")
        println("Minha idade é $idade e daqui 4 anos terei ${idade + 4}")
        println("tenho $altura de altura")
    }
    // Exercício 4 (Calculadora de limites)

    fun calculadora() {

        //vamos definir um limite de x -> 4
        val pontoAlvo = 4.0

        //definindo uma precisão pequena (erro)
        val delta = 0.000001

        //limite pela direita (ponto + delta)
        val limiteDireita = pontoAlvo + delta

        //limite pela esquerda (ponto - delta)
        val limiteEsquerda = pontoAlvo - delta

        //Se os valores forem próximos, o limite existe no ponto alvo
        if (abs(limiteDireita - limiteEsquerda) < 0.0001) {
            println("O limite de f(x) quando x tende a $pontoAlvo é aproximadamente $limiteDireita")
        } else {
            println("O limite não existe ou é uma indeterminação neste ponto.")
        }
    }
    //Usando a classe aluno (ex6)


    fun f(x: Double): Double {
        // Exemplo: (x² - 16) / (x - 4). Se x=4, o limite é 8.
        return (x * x - 16) / (x - 4)
    }

    //Exercício 5 (when)
    fun classificarTemperatura(temp: Double) {
        when {
            temp < 0 -> println("O clima é frio")
            temp in 0.0..15.0 -> println("O clima é um pouco quente")
            temp in 15.0..30.0 -> println("O clima é agradável")
            temp in 30.0..40.0 -> println("O clima é quente")
            else -> println("O clima é muito quente")

        }
    }

    //Exercicio 6 (criando classe aluno)
    class Aluno(val nome: String, var nota1: Double, var nota2: Double) {
        fun calcularMedia(): Double {
            return (nota1 + nota2) / 2
        }

        //Método para verificar media e situacao
        fun mostrarSituacao() {
            val media = calcularMedia()
            val situacao = if (media >= 7) "Aprovado" else "Reprovado"
            println("O aluno $nome teve média $media e está $situacao")
        }
    }
}

