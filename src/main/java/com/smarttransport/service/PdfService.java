
package com.smarttransport.service;

import com.itextpdf.barcodes.BarcodeQRCode;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.xobject.PdfFormXObject;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.properties.HorizontalAlignment;
import com.itextpdf.layout.properties.TextAlignment;

import com.smarttransport.model.Booking;
import com.smarttransport.model.Ticket;

import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

@Service
public class PdfService {

    public byte[] generateTicketPdf(Ticket ticket) {

        if (ticket == null || ticket.getBooking() == null) {
            throw new IllegalArgumentException(
                    "Ticket or booking details are missing."
            );
        }

        try (ByteArrayOutputStream outputStream =
                     new ByteArrayOutputStream()) {

            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdfDocument = new PdfDocument(writer);

            // A5 ticket page
            Document document = new Document(
                    pdfDocument,
                    PageSize.A5
            );

            document.setMargins(30, 30, 30, 30);

            Booking booking = ticket.getBooking();

            // Date format
            String journeyDate = booking.getJourneyDate() != null
                    ? booking.getJourneyDate().format(
                    DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                    : "Not available";

            String issueDate = ticket.getIssueDate() != null
                    ? ticket.getIssueDate().format(
                    DateTimeFormatter.ofPattern(
                            "dd-MM-yyyy HH:mm"))
                    : "Not available";

            String busNumber = booking.getBus() != null
                    ? booking.getBus().getBusNumber()
                    : "Not available";

            String source = booking.getRoute() != null
                    ? booking.getRoute().getSource()
                    : "Not available";

            String destination = booking.getRoute() != null
                    ? booking.getRoute().getDestination()
                    : "Not available";

            String passengerName = booking.getPassengerName() != null
                    ? booking.getPassengerName()
                    : "Not available";

            String passengerEmail = booking.getPassengerEmail() != null
                    ? booking.getPassengerEmail()
                    : "Not available";

            String passengerPhone = booking.getPassengerPhone() != null
                    ? booking.getPassengerPhone()
                    : "Not available";

            String paymentMethod = booking.getPaymentMethod() != null
                    ? booking.getPaymentMethod()
                    : "Not available";

            String paymentStatus = booking.getPaymentStatus() != null
                    ? booking.getPaymentStatus()
                    : "Not available";

            String bookingStatus = booking.getStatus() != null
                    ? booking.getStatus()
                    : "Not available";

            String ticketNumber = ticket.getTicketNumber() != null
                    ? ticket.getTicketNumber()
                    : "Not available";

            String fare = booking.getFare() != null
                    ? String.format("%.2f", booking.getFare())
                    : "0.00";

            String seats = booking.getSeatsBooked() != null
                    ? booking.getSeatsBooked().toString()
                    : "Not available";

            // Header
            document.add(
                    new Paragraph("SMART PUBLIC TRANSPORT")
                            .setBold()
                            .setFontSize(19)
                            .setFontColor(ColorConstants.BLUE)
                            .setTextAlignment(TextAlignment.CENTER)
            );

            document.add(
                    new Paragraph("MANAGEMENT SYSTEM")
                            .setBold()
                            .setFontSize(11)
                            .setTextAlignment(TextAlignment.CENTER)
            );

            document.add(
                    new Paragraph("E-TICKET")
                            .setBold()
                            .setFontSize(17)
                            .setFontColor(ColorConstants.DARK_GRAY)
                            .setTextAlignment(TextAlignment.CENTER)
                            .setMarginTop(12)
            );

            document.add(
                    new Paragraph("Keep this ticket for your journey.")
                            .setFontSize(9)
                            .setTextAlignment(TextAlignment.CENTER)
                            .setFontColor(ColorConstants.GRAY)
            );

            // Ticket details
            document.add(
                    new Paragraph("TICKET DETAILS")
                            .setBold()
                            .setFontSize(12)
                            .setFontColor(ColorConstants.BLUE)
                            .setMarginTop(15)
            );

            addDetail(document, "Ticket Number", ticketNumber);
            addDetail(document, "Booking ID",
                    String.valueOf(booking.getId()));
            addDetail(document, "Passenger Name", passengerName);
            addDetail(document, "Email", passengerEmail);
            addDetail(document, "Phone", passengerPhone);

            // Journey details
            document.add(
                    new Paragraph("JOURNEY DETAILS")
                            .setBold()
                            .setFontSize(12)
                            .setFontColor(ColorConstants.BLUE)
                            .setMarginTop(12)
            );

            addDetail(document, "Bus Number", busNumber);
            addDetail(document, "Source", source);
            addDetail(document, "Destination", destination);
            addDetail(document, "Journey Date", journeyDate);
            addDetail(document, "Seats Booked", seats);

            // Payment details
            document.add(
                    new Paragraph("PAYMENT DETAILS")
                            .setBold()
                            .setFontSize(12)
                            .setFontColor(ColorConstants.BLUE)
                            .setMarginTop(12)
            );

            addDetail(document, "Total Fare", "INR " + fare);
            addDetail(document, "Payment Method", paymentMethod);
            addDetail(document, "Payment Status", paymentStatus);
            addDetail(document, "Booking Status", bookingStatus);
            addDetail(document, "Ticket Issue Date", issueDate);

            // QR code content
            String qrText =
                    "SMART PUBLIC TRANSPORT\n" +
                            "Ticket Number: " + ticketNumber + "\n" +
                            "Booking ID: " + booking.getId() + "\n" +
                            "Passenger: " + passengerName + "\n" +
                            "Journey Date: " + journeyDate;

            // Generate QR code as a PDF object
            BarcodeQRCode qrCode = new BarcodeQRCode(qrText);

            PdfFormXObject qrCodeObject =
                    qrCode.createFormXObject(
                            ColorConstants.BLACK,
                            pdfDocument
                    );

            // Add QR code to PDF
            Image qrImage = new Image(qrCodeObject);

            qrImage.setWidth(110);
            qrImage.setHeight(110);
            qrImage.setHorizontalAlignment(
                    HorizontalAlignment.CENTER
            );
            qrImage.setMarginTop(12);

            document.add(
                    new Paragraph("SCAN QR CODE")
                            .setBold()
                            .setFontSize(11)
                            .setTextAlignment(TextAlignment.CENTER)
                            .setMarginTop(10)
            );

            document.add(qrImage);

            // Footer
            document.add(
                    new Paragraph(
                            "Thank you for choosing Smart Public Transport."
                    )
                            .setFontSize(9)
                            .setFontColor(ColorConstants.GRAY)
                            .setTextAlignment(TextAlignment.CENTER)
                            .setMarginTop(12)
            );

            document.add(
                    new Paragraph(
                            "This is a computer-generated ticket."
                    )
                            .setFontSize(8)
                            .setFontColor(ColorConstants.GRAY)
                            .setTextAlignment(TextAlignment.CENTER)
            );

            // Close PDF before returning its bytes
            document.close();

            return outputStream.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error while generating ticket PDF: "
                            + e.getMessage(),
                    e
            );
        }
    }

    // Helper method to add a detail row
    private void addDetail(
            Document document,
            String label,
            String value) {

        document.add(
                new Paragraph(label + ": " + value)
                        .setFontSize(10)
                        .setMarginTop(3)
                        .setMarginBottom(3)
        );
    }
}