package com.pavlenko.DzJPA.controller;

import com.pavlenko.DzJPA.entity.*;
import com.pavlenko.DzJPA.service.VideoRentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class VideoRentalController {

    @Autowired
    private VideoRentalService videoRentalService;

    /** Регистрация клиента */
    @PostMapping("/clients")
    public ResponseEntity<Client> registerClient(@RequestBody Client client) {
        Client saved = videoRentalService.registerClient(client);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    /** Получить всех клиентов */
    @GetMapping("/clients")
    public ResponseEntity<List<Client>> getAllClients() {
        return new ResponseEntity<>(videoRentalService.findAllClients(), HttpStatus.OK);
    }

    /** Добавить фильм */
    @PostMapping("/media")
    public ResponseEntity<Media> addMedia(@RequestBody Media media) {
        Media saved = videoRentalService.addMedia(media);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    /** Получить все фильмы */
    @GetMapping("/media")
    public ResponseEntity<List<Media>> getAllMedia() {
        return new ResponseEntity<>(videoRentalService.findAllMedia(), HttpStatus.OK);
    }

    /** Добавить сотрудника */
    @PostMapping("/employees")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
        Employee saved = videoRentalService.addEmployee(employee);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    /** Получить всех сотрудников */
    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return new ResponseEntity<>(videoRentalService.findAllEmployees(), HttpStatus.OK);
    }

    /** Выдать фильм клиенту */
    @PostMapping("/rent")
    public ResponseEntity<String> rentMedia(@RequestParam Long clientId,
                                            @RequestParam Long mediaId,
                                            @RequestParam Long employeeId) {
        try {
            videoRentalService.rentMedia(clientId, mediaId, employeeId);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /** Вернуть фильм */
    @PostMapping("/return/{rentalId}")
    public ResponseEntity<String> returnMedia(@PathVariable Long rentalId) {
        try {
            videoRentalService.returnMedia(rentalId);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /** Все активные прокаты */
    @GetMapping("/active")
    public ResponseEntity<List<MediaRental>> getActiveRentals() {
        return new ResponseEntity<>(videoRentalService.findAllActiveRentals(), HttpStatus.OK);
    }

    /** История прокатов клиента */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<MediaRental>> getClientHistory(@PathVariable Long clientId) {
        return new ResponseEntity<>(videoRentalService.getClientHistory(clientId), HttpStatus.OK);
    }

    /** История прокатов фильма */
    @GetMapping("/media/{mediaId}")
    public ResponseEntity<List<MediaRental>> getMediaHistory(@PathVariable Long mediaId) {
        return new ResponseEntity<>(videoRentalService.getMediaHistory(mediaId), HttpStatus.OK);
    }
}
