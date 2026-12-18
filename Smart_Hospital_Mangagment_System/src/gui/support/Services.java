package gui.support;

import service.AppointmentService;
import service.AuthenticationService;
import service.BillingService;
import service.ConsultationService;
import service.DoctorService;
import service.HospitalFacade;
import service.PatientService;
import service.PharmacyService;
import service.QueueService;
import service.ReportAccess;
import service.ReportServiceProxy;

/**
 * Gives the screens a service object for each action.
 * Every service loads its lists from the data files when it is created, so a new
 * object always sees the latest data (also changes made in another window), and
 * one service never overwrites another service's newer save.
 */
public final class Services {

    private Services() {
    }

    public static HospitalFacade facade() {
        return new HospitalFacade();
    }

    public static PatientService patients() {
        return new PatientService();
    }

    public static DoctorService doctors() {
        return new DoctorService();
    }

    public static AppointmentService appointments() {
        return new AppointmentService();
    }

    public static QueueService queue() {
        return new QueueService();
    }

    public static ConsultationService consultations() {
        return new ConsultationService();
    }

    public static PharmacyService pharmacy() {
        return new PharmacyService();
    }

    public static BillingService billing() {
        return new BillingService();
    }

    public static AuthenticationService users() {
        return new AuthenticationService();
    }

    /** Reports go through the proxy, which checks the user's role. */
    public static ReportAccess reports(Session session) {
        return new ReportServiceProxy(session.getUser());
    }
}
