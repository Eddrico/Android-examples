package com.example.sintax

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        variablesYConstantes()
        tiposDeDatos()
        sentenciaIf()
        sentenciaWhen()
        arrays()
        maps()
        loops()
        nullSafety()
        funciones()
        classes()
    }
}

private fun variablesYConstantes() {
    println("-----------variablesYConstantes-----------")
    // Variables
    var myFirstVariable = "test variable"
    var myFirstNumber = 1

    println(myFirstVariable)

    myFirstVariable = "first var"

    println(myFirstVariable)

    // No se puede asignar un tipo Int a una variable de tipo String
    //myFirstVariable = 1

    var mySecondVariable = "second"

    println(mySecondVariable)

    mySecondVariable = myFirstVariable

    println(mySecondVariable)

    myFirstVariable = "other text"

    println(myFirstVariable)

    // Constantes

    val myFirstConstant = "a unique text"

    println(myFirstConstant)

    // la constante no puede modificar
    //myFirstConstant = "nope"

    val mySecondConstant = myFirstVariable

    println(mySecondConstant)
}

private fun tiposDeDatos() {
    println("-----------tiposDeDatos-----------")
    // String
    val myString: String = "Hola"
    val myString2 = "mundo"
    val myString3 = myString + " " + myString2
    val myString4 = "$myString $myString2"
    println(myString3)
    println(myString4)

    // Enteros (Byte, Short, Int, Long)
    val myInt: Int = 1
    val myInt2 = 2
    val myInt3 = myInt + myInt2
    println(myInt3)

    // Decimales (Float, Double)
    val myFloat: Float = 1.5f
    val myDouble = 1.5
    val myDouble2 = 2.6
    val myDouble3 = 1 // En realidad este es Int
    val myDouble4 = myDouble + myDouble2 + myDouble3
    println(myDouble4)

    // Boolean (Bool)
    val myBool: Boolean = true
    val myBool2 = false
    println(myBool == myBool2)
    println(myBool && myBool2)

}

private fun sentenciaIf() {
    println("-----------sentenciaIf-----------")
    val myNumber = 71
    if (!(myNumber <= 10 && myNumber > 5) || myNumber == 53) {
        println("$myNumber es menor o igual que 10 y mayor que 5 o es igual a 53")
    } else if (myNumber != 70) {
        println("$myNumber no es igual a 70")
    } else {
        println("$myNumber es mayor que 10 o menor o igual que 5 y no es igual a 53")
    }
}

fun sentenciaWhen() {
    println("-----------sentenciaWhen-----------")
    // When con String
    val country = "Italia"

    when (country) {
        "España", "Mexico", "Perú", "Colombia", "Argentina" -> {
            println("El idioma es Español")
        }
        "EEUU" -> {
            println("El idioma es Inglés")
        }
        "Francia" -> {
            println("El idioma es Francés")
        }
        else -> {
            println("No conocemos el idioma")
        }
    }

    val age = 100
    when (age) {
        0, 1, 2 -> {
            println("Eres un bebé")
        }
        in 3..10 -> {
            println("Eres un niño")
        }
        in 11..17 -> {
            println("Eres un adolescente")
        }
        in 18..69 -> {
            println("Eres adulto")
        }
        in 70..99 -> {
            println("Eres anciano")
        }
        else -> {
            println("=O")
        }
    }

}

fun arrays() {
    println("-----------arrays-----------")
    val name = "marcos"
    val surname = "camacho"
    val company = "jala"
    val age = "32"

    // Creación de un Array
    val myArray = arrayListOf<String>()

    // Añadir datos de uno en uno
    myArray.add(name)
    myArray.add(surname)
    myArray.add(company)
    myArray.add(age)
    println(myArray)

    // Añadir un conjunto de datos

    myArray.addAll(listOf("many", "data"))
    println(myArray)

    // Acceso a datos
    val myCompany = myArray[2]
    println(myCompany)

    // Modificación de datos
    myArray[5] = "position 5"

    println(myArray)

    // Eliminar datos
    myArray.removeAt(4)
    println(myArray)

    // Recorrer datos
    myArray.forEach {
        println(it)
    }

    // Otras operaciones
    println(myArray.count())
    println(myArray.first())
    println(myArray.last())
    println(myArray.sort())
    myArray.clear()
    println(myArray.count())
}

fun maps() {
    println("-----------maps-----------")
    // Sintaxis
    var myMap: Map<String, Int> = mapOf()
    println(myMap)

    // Añadir elementos
    myMap = mutableMapOf("Brais" to 1, "Pedro" to 2, "Sara" to 5)
    println(myMap)

    // Añadir un solo valor
    myMap["Ana"] = 7
    myMap.put("María", 8)
    println(myMap)

    // Actualización de un dato
    myMap.put("Brais", 3)
    myMap["Brais"] = 4
    println(myMap)

    myMap.put("Marcos", 3)
    println(myMap)

    // Acceso a un dato
    println(myMap["Brais"])

    // Eliminar un dato
    myMap.remove("Brais")
    println(myMap)
}

private fun loops() {
    println("-----------loops-----------")
    // Bucles
    val myArray = listOf("Marcos", "Eddie", "Rico")
    val myMap = mutableMapOf("Marcos" to 1, "Eddie" to 2, "Rico" to 5)

    // For
    for (myString in myArray) {
        println(myString)
    }

    for (myElement in myMap) {
        println("${myElement.key}-${myElement.value}")
    }

    for (x in 0..10) {
        println(x)
    }
    // otra notacion
    for (x in 9 until 30) {
        println(x)
    }

    for (x in 0..10 step 2) {
        println(x)
    }

    for (x in 10 downTo 0 step 3) {
        println(x)
    }

    val myNumericArray = (0..20)
    for (myNum in myNumericArray) {
        println(myNum)
    }

    // While
    var x = 0
    while (x < 10) {
        println(x)
        x += 2
    }
}

fun nullSafety() {
    println("-----------nullSafety-----------")
    var myString = "a string"
    // myString = null  // da error de compilación
    println(myString)

    // Variable null safety
    var mySafetyString: String? = "var null safety"
    mySafetyString = null
    println(mySafetyString)

    mySafetyString = "cambia normal"
    println(mySafetyString)
    mySafetyString = null

    /* se supone que esto checkea que no sea null y permita imprimir un null o un vacio
    if (mySafetyString != null) {
        println(mySafetyString!!) // pero esto da error de firma por el tipo null
    } else {
        println(mySafetyString)
    }*/

    // Safe call
    println(mySafetyString?.length)

    mySafetyString = "null safety"
    mySafetyString?.let {
        println(it)
    } ?: run {
        println(mySafetyString)
    }

}

fun funciones() {
    println("-----------funciones-----------")
    //llamado
    sayHello()
    //con parametro
    sayMyName("Brais")
    //con parametros
    sayMyNameAndAge("Brais", 32)
    //con retorno
    val sumResult = sumTwoNumbers(10, 5)
    println(sumResult)
    println(sumTwoNumbers(15, 9))
    println(sumTwoNumbers(10, sumTwoNumbers(5, 5)))
}

fun sayHello() {
    println("Hola!")
}

// Funciones con un parámetro de entrada
fun sayMyName(name: String) {
    println("Hola, mi nombre es $name")
}

// Funciones con más de un parámetro de entrada
fun sayMyNameAndAge(name: String, age: Int) {
    println("mi nombre es $name y mi edad es $age")
}

// Funciones con un valor de retorno
fun sumTwoNumbers(firstNumber: Int, secondNumber: Int): Int {
    val sum = firstNumber + secondNumber
    return sum
}

class Programmer(val name: String, var age: Int, val languages: Array<Language>,
                 val friends: Array<Programmer>? = null) {
    enum class Language {
        KOTLIN,
        SWIFT,
        JAVA,
        JAVASCRIPT
    }

    fun code() {
        for (language in languages) {
            println("Estoy programando en $language")
        }
    }

}

fun classes() {
    println("-----------classes-----------")
    val brais = Programmer("Brais", 32, arrayOf(Programmer.Language.KOTLIN,
        Programmer.Language.SWIFT))
    println(brais.name)

    brais.age = 40
    brais.code()

    val sara = Programmer("Sara", 35, arrayOf(Programmer.Language.JAVA), arrayOf(brais))
    sara.code()

    println("${sara.friends?.first()?.name} es amigo de ${sara.name}")
}