class BichoVirtual {

    var nome = "Pompom"
    var nivelDeFome = 50
    var nivelFelicidade = 50
    var nivelCansaco = 0
    var idade = 0
    var vontadeBanheiro = 0
    var sujeira = 0
    var perdeu = false

    fun alimentar() {
        nivelDeFome -= 20
        vontadeBanheiro += 15
        nivelFelicidade += 5
        println("$nome comeu uma deliciosa alface! 🥬 Ela ficou mais feliz!")
        normalizarValores()
    }

    fun brincar() {
        nivelFelicidade += 15
        nivelCansaco += 20
        sujeira += 10
        println("$nome brincou devagarzinho... 🐢💚 mas ficou cansadinha 😴")
        normalizarValores()
    }

    fun descansar(horas: Int) {
        nivelCansaco -= horas * 20 // dorme muito, recupera bem
        nivelDeFome += horas * 5   // acorda com fome
        if (nivelCansaco < 0) nivelCansaco = 0
        println("$nome tirou uma soneca de $horas horas 😴💤")
    }

    fun verificarStatus() {
        println("----- STATUS DE $nome -----")
        println("Idade: $idade")
        println("Fome: $nivelDeFome")
        println("Felicidade: $nivelFelicidade")
        println("Cansaço: $nivelCansaco")
        println("Vontade de ir ao banheiro: $vontadeBanheiro")
        println("Sujeira: $sujeira")
        println("---------------------------")
    }

    fun passarTempo() {
        idade += 1
        nivelDeFome += 5
        nivelFelicidade -= 3
        nivelCansaco += 10
        vontadeBanheiro += 5
        sujeira += 5

        println("\n⏳ O tempo passou...")
        checarDerrota()
    }

    private fun checarDerrota() {
        if (nivelDeFome >= 100) {
            println("\n💀 $nome morreu de fome...")
            perdeu = true
            return
        }
        if (nivelFelicidade <= 0) {
            println("\n💀 $nome ficou infeliz demais...")
            perdeu = true
            return
        }
        if (nivelCansaco >= 100) {
            println("\n💀 $nome ficou exausta demais...")
            perdeu = true
            return
        }
        if (vontadeBanheiro >= 100) {
            println("\n💀 $nome não aguentou segurar... (derrota por banheiro)")
            perdeu = true
            return
        }
        if (sujeira >= 100) {
            println("\n💀 $nome ficou doente por sujeira excessiva...")
            perdeu = true
            return
        }
        if (idade >= 50) {
            println("\n🎉 PARABÉNS!!! $nome chegou à idade 50 e viveu feliz!!! 🐢💚")
            perdeu = true
        }
    }

    private fun normalizarValores() {
        if (nivelDeFome < 0) nivelDeFome = 0
        if (nivelFelicidade > 100) nivelFelicidade = 100
        if (nivelCansaco < 0) nivelCansaco = 0
    }
}
