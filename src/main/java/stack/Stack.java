package stack;

/*
 * Unterrichtsvorlage zur Implementation der NRW-Abiturklasse stack.Stack.
 * Grundlage: Originalfassung Generisch_02, QUA-LiS NRW (siehe unten).
 * Alle Methoden und Konstruktoren sind ohne Implementationslogik.
 * return null und return false sind ausschliesslich Platzhalter.
 * Die Vorlage ist kompilierbar, aber noch nicht funktionsfaehig.
 */
/**
 * <p>
 * Materialien zu den zentralen NRW-Abiturpruefungen im Fach Informatik ab 2018
 * </p>
 * <p>
 * Generische Klasse stack.Stack<ContentType>
 * </p>
 * <p>
 * Objekte der generischen Klasse stack.Stack (Keller, Stapel) verwalten beliebige
 * Objekte vom Typ ContentType nach dem Last-In-First-Out-Prinzip, d.h., das
 * zuletzt abgelegte Objekt wird als erstes wieder entnommen. Alle Methoden
 * haben eine konstante Laufzeit, unabhaengig von der Anzahl der verwalteten
 * Objekte.
 * </p>
 *
 * @author Qualitaets- und UnterstuetzungsAgentur - Landesinstitut fuer Schule
 * @version Generisch_02 2014-02-21
 */
public interface Stack<ContentType>
{
    /**
     * Die Anfrage liefert den Wert true, wenn der Stapel keine Objekte
     * enthaelt, sonst liefert sie den Wert false.
     *
     * @return true, falls der Stapel leer ist, sonst false
     */

    boolean isEmpty();

    /**
     * Das Objekt pContentType wird oben auf den Stapel gelegt. Falls
     * pContentType gleich null ist, bleibt der Stapel unveraendert.
     *
     * @param pContent
     *        das einzufuegende Objekt vom Typ ContentType
     */

    void push(ContentType pContent);

    /**
     * Das zuletzt eingefuegte Objekt wird von dem Stapel entfernt. Falls der
     * Stapel leer ist, bleibt er unveraendert.
     */

    void pop();

    /**
     * Die Anfrage liefert das oberste Stapelobjekt. Der Stapel bleibt
     * unveraendert. Falls der Stapel leer ist, wird null zurueckgegeben.
     *
     * @return das oberste Stackelement vom Typ ContentType oder null, falls
     *         der stack.Stack leer ist
     */

    ContentType top();
}
