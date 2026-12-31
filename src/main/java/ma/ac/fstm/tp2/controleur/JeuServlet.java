package ma.ac.fstm.tp2.controleur;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ma.ac.fstm.tp2.modele.Partie;
import ma.ac.fstm.tp2.modele.Partie.Bilan;

import java.io.IOException;

@WebServlet("/jeu")
public class JeuServlet extends HttpServlet {
    private static final String CLE_PARTIE = "partie";
    private static final String VUES = "/WEB-INF/vues/";

    @Override
    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException {
        HttpSession session = requete.getSession();
        Partie partie;
        synchronized (session) {
            partie = (Partie) session.getAttribute(CLE_PARTIE);
            if (partie == null) {
                partie = new Partie();
                session.setAttribute(CLE_PARTIE, partie);
            }
        }
        afficher(requete, reponse, partie.getBilan(), "");
    }

    @Override
    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException {
        HttpSession session = requete.getSession();
        Partie partie;
        synchronized (session) {
            partie = (Partie) session.getAttribute(CLE_PARTIE);
        }
        if (partie == null) {
            // Le prochain GET démarre la partie sans compter l'envoi orphelin.
            reponse.sendRedirect(reponse.encodeRedirectURL(requete.getContextPath() + "/jeu"),
                    HttpServletResponse.SC_SEE_OTHER);
            return;
        }

        Bilan bilan = partie.getBilan();
        if (bilan.terminee()) {
            afficher(requete, reponse, bilan, "");
            return;
        }

        String saisie = requete.getParameter("proposition");
        int proposition;
        try {
            proposition = saisie == null ? 0 : Integer.parseInt(saisie.strip());
        } catch (NumberFormatException exception) {
            proposition = 0;
        }
        if (proposition < Partie.MIN || proposition > Partie.MAX) {
            afficher(requete, reponse, partie.getBilan(), "Saisissez un entier entre 1 et 100.");
            return;
        }

        bilan = partie.jouer(proposition);
        String message = switch (bilan.resultat()) {
            case TROP_PETIT -> "Votre nombre est trop petit.";
            case TROP_GRAND -> "Votre nombre est trop grand.";
            default -> "";
        };
        afficher(requete, reponse, bilan, message);
    }

    private void afficher(HttpServletRequest requete, HttpServletResponse reponse, Bilan bilan, String message)
            throws ServletException, IOException {
        String vue = switch (bilan.resultat()) {
            case TROUVE -> "felicitations.jsp";
            case LIMITE_ATTEINTE -> "defaite.jsp";
            default -> "jeu.jsp";
        };
        requete.setAttribute("tentatives", bilan.tentatives());
        requete.setAttribute("tentativesMax", Partie.TENTATIVES_MAX);
        requete.setAttribute("message", message);
        requete.setAttribute("actionJeu", reponse.encodeURL(requete.getContextPath() + "/jeu"));
        requete.getRequestDispatcher(VUES + vue).forward(requete, reponse);
    }
}
