package com.tyler.finalproject.booking;

import com.tyler.finalproject.error.WorkshopNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/bookings")
    public String myBookings(Authentication authentication, Model model) {
        model.addAttribute("bookings", bookingService.findMyBookings(authentication.getName()));
        return "bookings/list";
    }

    @PostMapping("/workshops/{id}/book")
    public String book(@PathVariable Long id,
                       Authentication authentication,
                       RedirectAttributes flash) {
        try {
            String title = bookingService.book(authentication.getName(), id);
            flash.addFlashAttribute("successMessage", "You booked " + title + ".");
            return "redirect:/bookings";
        } catch (BookingRuleException ex) {
            flash.addFlashAttribute("errorMessage", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            flash.addFlashAttribute("errorMessage", "You have already booked this workshop.");
        }
        return "redirect:/workshops/" + id;
    }

    @PostMapping("/bookings/{id}/cancel")
    public String cancel(@PathVariable Long id,
                         Authentication authentication,
                         RedirectAttributes flash) {
        try {
            bookingService.cancel(authentication.getName(), id);
            flash.addFlashAttribute("successMessage", "Your booking was cancelled.");
        } catch (BookingRuleException ex) {
            flash.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/bookings";
    }

    @ExceptionHandler(WorkshopNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound() {
        return "error/404";
    }
}