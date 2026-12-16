package service;

import dao.GuestDAO;
import dao.RoomDAO;
import dao.EmployeeDAO;
import dao.ReservationDAO;

import model.Guest;
import model.Room;
import model.Employee;
import model.Reservation;

import exception.ReservationException;

import java.sql.SQLException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;

public class HotelSystem {

    private final GuestDAO guestDAO = new GuestDAO();
    private final RoomDAO roomDAO = new RoomDAO();
    private final EmployeeDAO employeeDAO = new EmployeeDAO();
    private final ReservationDAO reservationDAO = new ReservationDAO();

    // Guest Management

    public boolean addGuest(Guest guest) throws SQLException {
        return guestDAO.addGuest(guest);
    }

    public Guest findGuest(int id) throws SQLException {
        return guestDAO.findGuest(id);
    }

    public ArrayList<Guest> getAllGuests() throws SQLException {
        return guestDAO.getAllGuests();
    }

    public boolean updateGuest(Guest guest) throws SQLException {
        return guestDAO.updateGuest(guest);
    }

    public boolean deleteGuest(int id) throws SQLException {
        return guestDAO.deleteGuest(id);
    }

    // Room Management

    public boolean addRoom(Room room) throws SQLException {
        return roomDAO.addRoom(room);
    }

    public Room findRoom(int roomNumber) throws SQLException {
        return roomDAO.findRoom(roomNumber);
    }

    public ArrayList<Room> getAllRooms() throws SQLException {
        return roomDAO.getAllRooms();
    }

    public boolean updateRoom(Room room) throws SQLException {
        return roomDAO.updateRoom(room);
    }

    public boolean deleteRoom(int roomNumber) throws SQLException {
        return roomDAO.deleteRoom(roomNumber);
    }

    // Employee Management

    public boolean addEmployee(Employee employee, String password)
            throws SQLException, GeneralSecurityException {

        return employeeDAO.addEmployee(employee, password);
    }

    public Employee findEmployee(int id) throws SQLException {
        return employeeDAO.findEmployee(id);
    }

    public ArrayList<Employee> getAllEmployees() throws SQLException {
        return employeeDAO.getAllEmployees();
    }

    public boolean updateEmployee(Employee employee)
            throws SQLException {

        return employeeDAO.updateEmployee(employee);
    }

    public boolean deleteEmployee(int id) throws SQLException {
        return employeeDAO.deleteEmployee(id);
    }

    public Employee login(String username, String password)
            throws SQLException, GeneralSecurityException {

        return employeeDAO.login(username, password);
    }

    // Reservation Management

    public boolean createReservation(Reservation reservation)
            throws SQLException, ReservationException {

        return reservationDAO.createReservation(reservation);
    }

    public Reservation findReservation(int id)
            throws SQLException {

        return reservationDAO.findReservation(id);
    }

    public ArrayList<Reservation> getAllReservations()
            throws SQLException {

        return reservationDAO.getAllReservations();
    }

    public boolean modifyReservation(
            int id, String checkIn, String checkOut)
            throws SQLException, ReservationException {

        return reservationDAO.modifyReservation(
                id, checkIn, checkOut);
    }

    public boolean cancelReservation(int id)
            throws SQLException {

        return reservationDAO.cancelReservation(id);
    }

    public boolean isRoomAvailable(
            int roomNumber, String checkIn, String checkOut)
            throws SQLException, ReservationException {

        return reservationDAO.isRoomAvailable(
                roomNumber, checkIn, checkOut);
    }

    public void viewReservations() throws SQLException {

        for (Reservation reservation : getAllReservations()) {

            reservation.printDetails();

            System.out.println("--------------------");
        }
    }
    public boolean changePassword(int employeeId, String password)
            throws SQLException, GeneralSecurityException {

        return employeeDAO.changePassword(employeeId, password);
    }
}