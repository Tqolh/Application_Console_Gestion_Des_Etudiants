package com.example.application_console_gestion_des_etudient

data class Student(val name: String , var note :Int)

fun addStudent(list: MutableList<Student>){
    print("Entrez le nom de l'étudiant : ")
    val name = readLine().toString()

    print("Entrez la note : ")
    val note = readLine()!!.toInt()

    val etudiant = Student(name , note)
    list.add(etudiant)

    println("Étudiant ajouté avec succès ")
}

fun showStudent(list: MutableList<Student>){
    if(list.isEmpty()){
        println("Aucun étudiant dans la liste ")
    } else {
        println("Liste des étudiants :")
        for (student in list){
            println("Nom: ${student.name} | Note: ${student.note}")
        }
    }
}

fun deleteStudent(list: MutableList<Student>){
    print("Entrez le nom de l'étudiant à supprimer : ")
    val name = readLine().toString()

    val removed = list.removeIf { it.name == name }

    if(removed){
        println("Étudiant supprimé avec succès ")
    } else {
        println("Étudiant introuvable ")
    }
}

fun updateStudent(list: MutableList<Student>) {
    print("Entrez le nom de l'étudiant : ")
    val name = readLine().toString()

    val student = list.find { it.name == name }

    if (student != null) {
        print("Entrez la nouvelle note : ")
        val newNote = readLine()!!.toInt()

        student.note = newNote
        println("Note mise à jour avec succès ")
    } else {
        println("Étudiant introuvable ")
    }
}

fun main(){
    val students = mutableListOf<Student>()
    var choix: Int

    do {
        println(" MENU ")
        println("1. Ajouter un étudiant")
        println("2. Afficher les étudiants")
        println("3. Modifier la note d'un étudiant")
        println("4. Supprimer un étudiant")
        println("5. Quitter")

        print("Choisissez une option : ")
        choix = readLine()!!.toInt()

        when(choix){
            1 -> addStudent(students)
            2 -> showStudent(students)
            3 -> updateStudent(students)
            4 -> deleteStudent(students)
            5 -> println("Exit")
            else -> println("invalide choix")
        }

    } while (choix != 5)
}