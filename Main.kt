fun main (){
    println("Bem-vindo ao hora de codar 4! Escolha um exercício: ")

    println("Exercício 1")
    println("Exercício 2")
    println("Exercício 3")


    var opção = readln().toInt()

    when(opção) {
        1 -> ex1()
        2 -> ex2()
        3 -> ex3()
    }
}

fun ex1(){
    val estudantes = mutableListOf<String>()

    while (true) {
        println("Digite o nome do estudante (ou PARE para encerrar):")
        val nome = readLine() ?: ""

        if (nome.uppercase() == "PARE") { //uppercase usado para aceitar pare e PARE
            break
        }

        estudantes.add(nome)
    }

    println("Programa encerrado!")
    println("Quantidade de estudantes cadastrados: ${estudantes.size}")
    println("Lista de estudantes:")

    for (estudante in estudantes) {
        println("- $estudante")
    }
}

fun ex2(){
    val planetas = arrayOf("Terra", "Marte", "Vênus", "Mercúrio", "Jupiter", "Saturno","Urano", "Netuno")

    println("Digite o nome de um planeta:")
    val nome_planeta = readln() ?:""

    if (nome_planeta in planetas){
        println("O planeta $nome_planeta está na lista!")
    }else{
        println("O planeta $nome_planeta não está na lista")
    }

}

fun ex3(){
    println("Bem-vindo ao mercadinho do proa! O melhor lugar para fazer suas compras")
    val lista_frutas = mutableListOf("Maçã", "Banana", "Goiaba", "Pera", "Uva", "Morango")
    println("Esses são os nossos produtos: $lista_frutas")

    while (lista_frutas.isNotEmpty()){
        println("Escolha um de nossos produtos:")
        val produto_Escolhido = readln() ?:""

        if (produto_Escolhido in lista_frutas){
            lista_frutas.remove(produto_Escolhido)
            println("A compra foi efetuada com sucesso")
        }else{
            println("produto indisponível no nosso mercado")
        }
        println("Produtos restantes: $lista_frutas")

    }
    println("Você comprou todos os nossos produtos, Muito obrigado!")
}