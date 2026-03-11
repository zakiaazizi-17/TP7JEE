package com.example.student_management.controllers;

import com.example.student_management.entities.Student;
import com.example.student_management.services.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

// Indique que cette classe est un contrôleur REST
// Les méthodes retourneront directement des réponses JSON
@RestController

// Préfixe commun pour toutes les routes de ce contrôleur
@RequestMapping("/students")
public class StudentController {

    // Injection automatique du service qui contient la logique métier
    @Autowired
    private StudentService studentService;

    // Endpoint pour enregistrer un nouvel étudiant dans la base de données
    // Reçoit un objet Student en JSON dans le body de la requête
    @PostMapping("/save")
    public ResponseEntity<Student> save(@RequestBody Student student) {

        // Appel du service pour sauvegarder l'étudiant
        Student savedStudent = studentService.save(student);

        // Retourne l'étudiant sauvegardé avec le statut HTTP 201 (Created)
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // Endpoint permettant de supprimer un étudiant à partir de son id
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {

        // Appel du service pour supprimer l'étudiant
        boolean deleted = studentService.delete(id);

        // Si la suppression a réussi on retourne 204 (No Content)
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        // Si l'étudiant n'existe pas on retourne 404 (Not Found)
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint pour récupérer la liste de tous les étudiants
    @GetMapping("/all")
    @Operation(summary = "Récupérer tous les étudiants")
    public ResponseEntity<List<Student>> findAll() {

        // Appel du service pour récupérer tous les étudiants
        List<Student> students = studentService.findAll();

        // Retourne la liste avec le statut HTTP 200 (OK)
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    // Endpoint qui retourne le nombre total d'étudiants enregistrés
    @GetMapping("/count")
    public ResponseEntity<Long> countStudent() {

        // Appel du service pour compter les étudiants
        long count = studentService.countStudents();

        // Retourne le nombre avec le statut 200
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    // Endpoint permettant de récupérer le nombre d'étudiants par année
    @GetMapping("/byYear")
    public ResponseEntity<Collection<?>> findByYear() {

        // Appel du service pour obtenir les statistiques par année
        Collection<?> studentsByYear = studentService.findNbrStudentByYear();

        // Retourne les résultats sous forme de collection
        return new ResponseEntity<>(studentsByYear, HttpStatus.OK);
    }
}