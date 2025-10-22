package com.pavlenko.DzJPA.service;

import com.pavlenko.DzJPA.entity.*;
import com.pavlenko.DzJPA.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class VideoRentalService {

    @Autowired
    private ClientRepository clientRepo;

    @Autowired
    private EmployeeRepository employeeRepo;

    @Autowired
    private MediaRepository mediaRepo;

    @Autowired
    private MediaRentalRepository rentalRepo;

    @Autowired
    private RentalPointRepository rentalPointRepo;

    /** Регистрация нового клиента */
    public Client registerClient(Client client) {
        return clientRepo.saveAndFlush(client);
    }

    /** Добавить новый фильм */
    public Media addMedia(Media media) {
        return mediaRepo.saveAndFlush(media);
    }

    /** Добавить сотрудника */
    public Employee addEmployee(Employee employee) {
        return employeeRepo.saveAndFlush(employee);
    }

    /** Добавить пункт проката */
    public RentalPoint addRentalPoint(RentalPoint rentalPoint) {
        return rentalPointRepo.saveAndFlush(rentalPoint);
    }

    /** Получить список всех клиентов */
    public List<Client> findAllClients() {
        return clientRepo.findAll();
    }

    /** Получить список всех фильмов */
    public List<Media> findAllMedia() {
        return mediaRepo.findAll();
    }

    /** Получить список всех сотрудников */
    public List<Employee> findAllEmployees() {
        return employeeRepo.findAll();
    }

    /** Получить все активные прокаты */
    public List<MediaRental> findAllActiveRentals() {
        return rentalRepo.findByClosedFalse();
    }

    /** История всех прокатов клиента */
    public List<MediaRental> getClientHistory(Long clientId) {
        return rentalRepo.findByClientId(clientId);
    }

    /** История всех прокатов конкретного фильма */
    public List<MediaRental> getMediaHistory(Long mediaId) {
        return rentalRepo.findByMediaId(mediaId);
    }

    /** Выдать фильм клиенту */
    public void rentMedia(Long clientId, Long mediaId, Long employeeId) throws Exception {
        Client client = clientRepo.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));
        Media media = mediaRepo.findById(mediaId)
                .orElseThrow(() -> new RuntimeException("Фильм не найден"));
        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Сотрудник не найден"));

        List<MediaRental> active = rentalRepo.findByMediaIdAndClosedFalse(mediaId);
        if (!active.isEmpty()) {
            throw new Exception("Фильм уже выдан");
        }

        MediaRental rental = new MediaRental(
                client,
                media,
                employee,
                LocalDate.now(),
                false
        );

        rentalRepo.save(rental);
    }

    /** Вернуть фильм */
    public void returnMedia(Long rentalId) {
        MediaRental rental = rentalRepo.findById(rentalId)
                .orElseThrow(() -> new RuntimeException("Запись не найдена"));

        if (rental.getClosed()) throw new RuntimeException("Фильм уже возвращён");

        rental.setClosed(true);
        rental.setReturnDate(LocalDate.now());
        rentalRepo.save(rental);
    }
}
