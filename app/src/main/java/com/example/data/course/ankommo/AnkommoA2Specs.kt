package com.example.data.course.ankommo

import com.example.data.course.CefrLevel
import com.example.data.course.Speaker
import com.example.data.course.WordGender
import com.example.data.course.WordVisualKey

/**
 * 27 additional A2 chapters (A2_8..A2_34), completing Ankommo's exact 34-chapter A2 track.
 */
object AnkommoA2Specs {
    val chapters: List<AnkommoTopicSpec> = listOf(
        spec(
            "A2_8", "A2-8", "Wohnungssuche & Besichtigung", "Flat hunting, rental ads and viewing apartments",
            "Wechselpräpositionen (Dativ)", "Die Wohnung liegt in der Nähe vom Park.",
            "Static location (wo?) uses Dativ: in der Küche, auf dem Balkon.",
            "Say 'in der Stadt' (static) vs 'in die Stadt' (direction).",
            Speaker.SARA, Speaker.ALI, WordVisualKey.HOME_KEY,
            v("Miete", WordGender.DIE, "rent", "Die Miete beträgt achthundert Euro.", "The rent is eight hundred euros.",
              "Kaution", WordGender.DIE, "deposit", "Die Kaution ist zwei Monatsmieten.", "The deposit is two months' rent.",
              "Balkon", WordGender.DER, "balcony", "Die Wohnung hat einen kleinen Balkon.", "The flat has a small balcony.",
              "Besichtigung", WordGender.DIE, "viewing", "Die Besichtigung ist morgen um fünf.", "The viewing is tomorrow at five."),
            "Die helle Wohnung liegt im dritten Stock mit Balkon.", "The bright flat is on the third floor with a balcony.",
            "Wie hoch sind die Nebenkosten pro Monat?", "How high are the utility costs per month?"
        ),
        spec(
            "A2_9", "A2-9", "Mietvertrag & Handwerker", "Rental contracts, repairs and reporting flat issues",
            "weil / denn (Begründung)", "Ich rufe an, weil die Heizung kaputt ist.",
            "After 'weil', the conjugated verb moves to the very end of the clause.",
            "Say 'weil es kalt ist' — never 'weil es ist kalt'.",
            Speaker.HERR_WEBER, Speaker.OMAR, WordVisualKey.HOME_KEY,
            v("Heizung", WordGender.DIE, "heating", "Die Heizung funktioniert seit gestern nicht.", "The heating hasn't worked since yesterday.",
              "Vermieter", WordGender.DER, "landlord", "Ich informiere meinen Vermieter sofort.", "I inform my landlord immediately.",
              "Handwerker", WordGender.DER, "technician", "Der Handwerker kommt am Dienstag.", "The technician is coming on Tuesday.",
              "Vertrag", WordGender.DER, "contract", "Bitte lesen Sie den Vertrag genau.", "Please read the contract carefully."),
            "Ich schreibe dem Vermieter, weil das Fenster klemmt.", "I write to the landlord because the window is stuck.",
            "Wann kann der Handwerker vorbeikommen?", "When can the technician stop by?"
        ),
        spec(
            "A2_10", "A2-10", "Gefallen, Helfen & Danken", "Key Dativ verbs in daily favors and compliments",
            "Dativ-Verben", "Kannst du mir bitte kurz helfen?",
            "Verbs like helfen, danken, gefallen, gehören always take a Dativ person.",
            "Say 'Das gefällt mir' — never 'Das gefällt mich'.",
            Speaker.LENA, Speaker.OMAR, WordVisualKey.SOFA_EVENING,
            v("Hilfe", WordGender.DIE, "help", "Vielen Dank für deine schnelle Hilfe.", "Thank you for your quick help.",
              "Tipp", WordGender.DER, "tip", "Dein Tipp hilft mir wirklich weiter.", "Your tip really helps me further.",
              "Nachbarin", WordGender.DIE, "neighbor (f.)", "Unsere Nachbarin dankt uns freundlich.", "Our neighbor thanks us warmly.",
              "Idee", WordGender.DIE, "idea", "Diese Idee gefällt allen sehr gut.", "Everyone likes this idea very much."),
            "Die neue Jacke gefällt mir sehr und passt gut.", "I really like the new jacket and it fits well.",
            "Kann ich Ihnen mit den Taschen helfen?", "Can I help you with the bags?"
        ),
        spec(
            "A2_11", "A2-11", "Perfekt mit haben & sein", "Talking naturally about yesterday and last weekend",
            "Perfekt (Partizip II)", "Gestern bin ich nach Hamburg gefahren.",
            "Movement or state-change verbs (gehen, fahren, bleiben, passieren) use 'sein'.",
            "Say 'Ich bin gekommen' — not 'Ich habe gekommen'.",
            Speaker.ALI, Speaker.SARA, WordVisualKey.TRAIN_TRAVEL,
            v("Ausflug", WordGender.DER, "trip", "Wir haben einen schönen Ausflug gemacht.", "We took a nice trip.",
              "Wochenende", WordGender.DAS, "weekend", "Am Wochenende bin ich zu Hause geblieben.", "On the weekend I stayed home.",
              "Foto", WordGender.DAS, "photo", "Ich habe viele Fotos aufgenommen.", "I took many photos.",
              "Besuch", WordGender.DER, "visit", "Unser Besuch ist pünktlich angekommen.", "Our guest arrived on time."),
            "Am Sonntag habe ich gekocht und Freunde getroffen.", "On Sunday I cooked and met friends.",
            "Was hast du letztes Wochenende gemacht?", "What did you do last weekend?"
        ),
        spec(
            "A2_12", "A2-12", "Präteritum im Alltag", "Simple past for sein, haben and modal verbs",
            "Präteritum (war/hatte/musste)", "Ich war müde, deshalb hatte ich keine Lust.",
            "Even in spoken German, use Präteritum for sein, haben and modal verbs.",
            "Prefer 'Ich war in Berlin' over 'Ich bin in Berlin gewesen'.",
            Speaker.BRUNO, Speaker.LENA, WordVisualKey.ALARM_CLOCK,
            v("Stress", WordGender.DER, "stress", "Gestern hatte ich viel Stress im Büro.", "Yesterday I had a lot of stress at work.",
              "Meeting", WordGender.DAS, "meeting", "Das Meeting war zum Glück kurz.", "Thankfully the meeting was short.",
              "Pause", WordGender.DIE, "break", "Ich konnte nur eine kurze Pause machen.", "I could only take a short break.",
              "Ergebnis", WordGender.DAS, "result", "Am Ende war das Ergebnis sehr gut.", "In the end the result was very good."),
            "Ich musste lange arbeiten und war spät zu Hause.", "I had to work long and was home late.",
            "Warum warst du gestern nicht im Kurs?", "Why were you not in class yesterday?"
        ),
        spec(
            "A2_13", "A2-13", "Bedingungen mit wenn", "Expressing conditions and habits with 'wenn'",
            "Nebensatz: wenn", "Wenn es regnet, nehme ich den Bus.",
            "When a 'wenn' clause comes first, the main verb follows right after the comma.",
            "Remember verb-comma-verb: 'Wenn ich Zeit habe, lerne ich.'",
            Speaker.SARA, Speaker.HERR_WEBER, WordVisualKey.BOOK_QUESTION,
            v("Zeit", WordGender.DIE, "time", "Wenn ich Zeit habe, treibe ich Sport.", "When I have time, I do sports.",
              "Lust", WordGender.DIE, "mood/desire", "Wenn du Lust hast, kochen wir zusammen.", "If you feel like it, we cook together.",
              "Pause", WordGender.DIE, "pause", "Wenn du müde bist, mach eine Pause.", "If you are tired, take a break.",
              "Regenschirm", WordGender.DER, "umbrella", "Nimm den Schirm mit, wenn es regnet.", "Take the umbrella if it rains."),
            "Wenn ich mehr übe, spreche ich sicherer Deutsch.", "When I practice more, I speak German more confidently.",
            "Was machst du, wenn du frei hast?", "What do you do when you have time off?"
        ),
        spec(
            "A2_14", "A2-14", "Meinungen mit dass", "Sharing thoughts, news and facts using 'dass'",
            "Nebensatz: dass", "Ich denke, dass Deutsch logisch ist.",
            "Always put a comma before 'dass' and send the verb to the end.",
            "Do not confuse 'das' (article/pronoun) with 'dass' (conjunction).",
            Speaker.OMAR, Speaker.SARA, WordVisualKey.BOOK_QUESTION,
            v("Meinung", WordGender.DIE, "opinion", "Ich bin der Meinung, dass die Idee gut ist.", "I am of the opinion that the idea is good.",
              "Wahrheit", WordGender.DIE, "truth", "Ich weiß, dass du die Wahrheit sagst.", "I know that you are telling the truth.",
              "Nachricht", WordGender.DIE, "news/message", "Er schreibt eine Nachricht, dass der Zug Verspätung hat.", "He sends a message that the train is delayed.",
              "Hoffnung", WordGender.DIE, "hope", "Ich hoffe, dass alles klappt.", "I hope that everything works out."),
            "Ich bin sicher, dass du den Test bestehst.", "I am sure that you will pass the test.",
            "Glaubst du, dass das Wetter besser wird?", "Do you believe the weather will get better?"
        ),
        spec(
            "A2_15", "A2-15", "Folge & Grund mit deshalb", "Linking cause and result with 'deshalb' and 'trotzdem'",
            "deshalb • Position 1/2", "Es regnet, deshalb bleibe ich drinnen.",
            "After 'deshalb', the verb MUST come immediately in Position 2.",
            "Say 'deshalb komme ich' — never 'deshalb ich komme'.",
            Speaker.HERR_WEBER, Speaker.LENA, WordVisualKey.PUNCTUAL_WATCH,
            v("Stau", WordGender.DER, "traffic jam", "Es gibt Stau, deshalb fahre ich U-Bahn.", "There is traffic, so I take the subway.",
              "Erkältung", WordGender.DIE, "cold (illness)", "Ich habe eine Erkältung, deshalb bleibe ich im Bett.", "I have a cold, so I stay in bed.",
              "Prüfung", WordGender.DIE, "exam", "Bald ist die Prüfung, deshalb lerne ich täglich.", "The exam is soon, so I study daily.",
              "Verspätung", WordGender.DIE, "delay", "Der Bus hat Verspätung, deshalb warte ich.", "The bus is late, so I wait."),
            "Ich bin früh losgegangen, deshalb war ich pünktlich.", "I left early, therefore I was on time.",
            "Warum hast du den Termin abgesagt?", "Why did you cancel the appointment?"
        ),
        spec(
            "A2_16", "A2-16", "Einkaufen, Reklamation & Umtausch", "Returning defective items and asking for refunds",
            "Adjektivendungen (ein/eine)", "Ich möchte diese kaputte Lampe umtauschen.",
            "After indefinite articles, adjectives show gender signals (ein neuer Tisch, eine neue Jacke).",
            "Always bring the receipt ('Kassenbon') when returning goods.",
            Speaker.LENA, Speaker.ALI, WordVisualKey.SHOPPING_BAG,
            v("Kassenbon", WordGender.DER, "receipt", "Haben Sie den Kassenbon dabei?", "Do you have the receipt with you?",
              "Garantie", WordGender.DIE, "warranty", "Das Gerät hat zwei Jahre Garantie.", "The device has a two-year warranty.",
              "Umtausch", WordGender.DER, "exchange", "Ist ein Umtausch möglich?", "Is an exchange possible?",
              "Rabatt", WordGender.DER, "discount", "Auf diese Schuhe gibt es Rabatt.", "There is a discount on these shoes."),
            "Das Ladegerät funktioniert nicht, ich möchte es umtauschen.", "The charger does not work; I would like to exchange it.",
            "Möchten Sie das Geld zurück oder ein neues Produkt?", "Would you like your money back or a new product?"
        ),
        spec(
            "A2_17", "A2-17", "Restaurant & Beschwerde", "Ordering politely, dietary needs and fixing order errors",
            "Konjunktiv II (könnte/hätte)", "Könnten Sie bitte noch eine Gabel bringen?",
            "Polite requests soften commands with 'könnten' and 'würden'.",
            "Use 'Entschuldigung, ich glaube, hier fehlt...' instead of blunt criticism.",
            Speaker.OMAR, Speaker.LENA, WordVisualKey.COFFEE_BREAKFAST,
            v("Trinkgeld", WordGender.DAS, "tip", "Stimmt so, behalten Sie das Trinkgeld.", "Keep the change, keep the tip.",
              "Allergie", WordGender.DIE, "allergy", "Ich habe eine Allergie gegen Nüsse.", "I have an allergy to nuts.",
              "Gericht", WordGender.DAS, "dish", "Dieses Gericht ist mir leider zu kalt.", "This dish is unfortunately too cold for me.",
              "Reservierung", WordGender.DIE, "reservation", "Wir haben eine Reservierung auf den Namen Ali.", "We have a reservation under Ali."),
            "Könnten wir bitte getrennt bezahlen?", "Could we please pay separately?",
            "Hat Ihnen das Essen geschmeckt?", "Did you enjoy the meal?"
        ),
        spec(
            "A2_18", "A2-18", "Apotheke & Gesund bleiben", "Symptoms, prescriptions and healthy habits",
            "sollen (Ratschlag)", "Sie sollen viel Tee trinken und schlafen.",
            "Use 'sollen' to pass on advice or a doctor's recommendation.",
            "Say 'Nehmen Sie die Tablette' (Imperativ) for direct instructions.",
            Speaker.SARA, Speaker.OMAR, WordVisualKey.MEDICAL_CROSS,
            v("Rezept", WordGender.DAS, "prescription", "Hier ist mein Rezept vom Arzt.", "Here is my prescription from the doctor.",
              "Tablette", WordGender.DIE, "pill/tablet", "Nehmen Sie zweimal täglich eine Tablette.", "Take one tablet twice a day.",
              "Husten", WordGender.DER, "cough", "Gegen den Husten hilft dieser Sirup.", "This syrup helps against the cough.",
              "Ernährung", WordGender.DIE, "nutrition", "Gesunde Ernährung ist sehr wichtig.", "Healthy nutrition is very important."),
            "Der Arzt sagt, ich soll drei Tage im Bett bleiben.", "The doctor says I should stay in bed for three days.",
            "Wie oft muss ich dieses Medikament nehmen?", "How often must I take this medicine?"
        ),
        spec(
            "A2_19", "A2-19", "Reflexivverben im Alltag", "Daily actions with sich freuen, sich ärgern, sich beeilen",
            "Reflexivpronomen (mich/dich/sich)", "Ich freue mich auf das Wochenende.",
            "Place 'mich/dich/sich' directly after the conjugated verb in normal order.",
            "Notice preposition choice: sich freuen AUF (future) vs ÜBER (now/past).",
            Speaker.ALI, Speaker.LENA, WordVisualKey.SHOWER,
            v("Laune", WordGender.DIE, "mood", "Ich habe heute richtig gute Laune.", "I am in a really good mood today.",
              "Entspannung", WordGender.DIE, "relaxation", "Nach der Arbeit brauche ich Entspannung.", "After work I need relaxation.",
              "Plan", WordGender.DER, "plan", "Ich bereite mich auf meinen Plan für die Reise vor.", "I prepare myself for my travel plan.",
              "Treffen", WordGender.DAS, "meetup", "Ich freue mich schon auf unser Treffen.", "I am already looking forward to our meetup."),
            "Ich beeile mich, weil der Zug gleich abfährt.", "I hurry because the train departs soon.",
            "Worauf freust du dich diese Woche?", "What are you looking forward to this week?"
        ),
        spec(
            "A2_20", "A2-20", "Bewerbung & Lebenslauf", "Simple job ads, strengths and writing a short CV",
            "Indirekte Fragen (ob/wann)", "Können Sie sagen, wann die Stelle beginnt?",
            "Indirect questions send the verb to the end, just like 'dass' or 'weil'.",
            "Use 'ob' when there is no W-question word (yes/no question).",
            Speaker.HERR_WEBER, Speaker.SARA, WordVisualKey.WORK_EMAIL,
            v("Lebenslauf", WordGender.DER, "CV/resume", "Mein Lebenslauf liegt im Anhang.", "My CV is in the attachment.",
              "Stelle", WordGender.DIE, "job position", "Ich interessiere mich für die Stelle.", "I am interested in the position.",
              "Erfahrung", WordGender.DIE, "experience", "Ich habe zwei Jahre Erfahrung.", "I have two years of experience.",
              "Stärke", WordGender.DIE, "strength", "Teamarbeit ist meine große Stärke.", "Teamwork is my great strength."),
            "Ich möchte wissen, ob die Stelle noch frei ist.", "I would like to know if the position is still open.",
            "Welche Erfahrungen bringen Sie mit?", "What experience do you bring with you?"
        ),
        spec(
            "A2_21", "A2-21", "Arbeitsalltag & Kollegen", "Small talk, sick notes and teamwork emails",
            "seit / für / vor", "Ich arbeite seit einem Jahr hier.",
            "Use 'seit' (+ Dativ) for actions that started in the past and continue now.",
            "Use 'vor einem Jahr' only for completed past events.",
            Speaker.HERR_WEBER, Speaker.ALI, WordVisualKey.OFFICE_MEETING,
            v("Kollege", WordGender.DER, "colleague", "Mein Kollege hilft mir beim Projekt.", "My colleague helps me with the project.",
              "Krankmeldung", WordGender.DIE, "sick note", "Ich schicke meine Krankmeldung per E-Mail.", "I send my sick note by email.",
              "Überstunde", WordGender.DIE, "overtime hour", "Heute mache ich eine Überstunde.", "Today I am working an hour of overtime.",
              "Projekt", WordGender.DAS, "project", "Unser Projekt läuft sehr gut.", "Our project is going very well."),
            "Ich bin seit drei Tagen krank und bleibe zu Hause.", "I have been sick for three days and stay home.",
            "Wie lange arbeiten Sie schon in dieser Firma?", "How long have you already been working at this company?"
        ),
        spec(
            "A2_22", "A2-22", "Bahnhof, Flug & Hotelprobleme", "Handling delays, lost bags and room changes",
            "Präteritum + Perfekt Mix", "Der Flug war verspätet, deshalb habe ich gewartet.",
            "Combine Präteritum (war/konnte) with Perfekt for clear travel stories.",
            "Learn airport signs: Abflug, Ankunft, Ausgang, Gepäckausgabe.",
            Speaker.OMAR, Speaker.SARA, WordVisualKey.TRAIN_TRAVEL,
            v("Anschluss", WordGender.DER, "connecting train", "Ich habe meinen Anschluss verpasst.", "I missed my connecting train.",
              "Gepäck", WordGender.DAS, "luggage", "Mein Gepäck ist noch nicht angekommen.", "My luggage has not arrived yet.",
              "Schalter", WordGender.DER, "ticket counter", "Gehen Sie bitte zum Schalter.", "Please go to the counter.",
              "Bestätigung", WordGender.DIE, "confirmation", "Hier ist die Buchungsbestätigung.", "Here is the booking confirmation."),
            "Mein Zug hatte Verspätung, also habe ich umgebucht.", "My train was delayed, so I rebooked.",
            "Kann ich mein Ticket auf morgen umbuchen?", "Can I rebook my ticket to tomorrow?"
        ),
        spec(
            "A2_23", "A2-23", "Stadtteile & Sehenswürdigkeiten", "Comparing places, museums and recommending spots",
            "Komparativ & Superlativ", "Der Park ist ruhiger als die Innenstadt.",
            "Use 'als' with comparative (bigger than) and 'so ... wie' for equality.",
            "Say 'besser als' — never 'besser wie' in standard German.",
            Speaker.LENA, Speaker.ALI, WordVisualKey.MAP_COMPASS,
            v("Museum", WordGender.DAS, "museum", "Das Museum ist sonntags oft günstiger.", "The museum is often cheaper on Sundays.",
              "Brücke", WordGender.DIE, "bridge", "Von der Brücke hat man eine tolle Aussicht.", "From the bridge you have a great view.",
              "Aussicht", WordGender.DIE, "view", "Die Aussicht ist am Abend am schönsten.", "The view is prettiest in the evening.",
              "Zentrum", WordGender.DAS, "city center", "Das Zentrum ist zu Fuß gut erreichbar.", "The center is easily reached on foot."),
            "Berlin ist größer als München, aber beide sind spannend.", "Berlin is bigger than Munich, but both are exciting.",
            "Welche Sehenswürdigkeit empfiehlst du mir?", "Which landmark do you recommend to me?"
        ),
        spec(
            "A2_24", "A2-24", "Medien, Smartphone & Internet", "Apps, passwords, online shopping and digital safety",
            "Infinitiv mit zu", "Es ist wichtig, ein sicheres Passwort zu wählen.",
            "Place 'zu' right before the infinitive verb (inside separable verbs: anzumelden).",
            "Do NOT use 'zu' after modal verbs (können, müssen, wollen).",
            Speaker.ALI, Speaker.OMAR, WordVisualKey.HOBBY_MEDIA,
            v("Passwort", WordGender.DAS, "password", "Teilen Sie Ihr Passwort niemals.", "Never share your password.",
              "WLAN", WordGender.DAS, "Wi-Fi", "Wie lautet das WLAN-Passwort?", "What is the Wi-Fi password?",
              "Nachricht", WordGender.DIE, "notification/message", "Ich schalte nachts die Nachrichten aus.", "I turn off notifications at night.",
              "App", WordGender.DIE, "app", "Diese App hilft mir beim Lernen.", "This app helps me learn."),
            "Es macht Spaß, kurze Podcasts auf Deutsch zu hören.", "It is fun to listen to short podcasts in German.",
            "Welche App benutzt du für den Alltag?", "Which app do you use for daily life?"
        ),
        spec(
            "A2_25", "A2-25", "Bank, Verträge & Versicherungen", "Transfers, standing orders and basic insurance",
            "von ... bis / ab / bis", "Die Überweisung dauert ein bis zwei Tage.",
            "Use 'ab' for starting points and 'bis' for deadlines without an article.",
            "Say 'ab Montag' and 'bis Freitag' for clear dates.",
            Speaker.HERR_WEBER, Speaker.OMAR, WordVisualKey.PRICE_TAG,
            v("Überweisung", WordGender.DIE, "bank transfer", "Ich mache die Überweisung online.", "I make the bank transfer online.",
              "Versicherung", WordGender.DIE, "insurance", "Eine Haftpflichtversicherung ist sinnvoll.", "Liability insurance is sensible.",
              "Gebühr", WordGender.DIE, "fee", "Das Konto hat keine monatliche Gebühr.", "The account has no monthly fee.",
              "Frist", WordGender.DIE, "deadline", "Bitte beachten Sie die Frist.", "Please observe the deadline."),
            "Die Miete wird jeden Monat automatisch überwiesen.", "The rent is transferred automatically every month.",
            "Wann muss ich den Vertrag kündigen?", "When do I need to cancel the contract?"
        ),
        spec(
            "A2_26", "A2-26", "Feste, Traditionen & Kultur", "Public holidays, celebrations and visiting German homes",
            "zum / zur + Dativ", "Wir bringen zum Essen einen Kuchen mit.",
            "Say 'Vielen Dank für...' (+ Akkusativ) and 'Alles Gute zu...' (+ Dativ).",
            "Bring a small gift or flowers when invited to dinner.",
            Speaker.SARA, Speaker.LENA, WordVisualKey.HOBBY_MEDIA,
            v("Feiertag", WordGender.DER, "public holiday", "Am Feiertag sind die Geschäfte geschlossen.", "On public holidays shops are closed.",
              "Tradition", WordGender.DIE, "tradition", "Diese Tradition gibt es seit vielen Jahren.", "This tradition has existed for many years.",
              "Kuchen", WordGender.DER, "cake", "Ich habe selbst einen Kuchen gebacken.", "I baked a cake myself.",
              "Gast", WordGender.DER, "guest", "Die Gäste kommen gegen sieben Uhr.", "The guests arrive around seven o'clock."),
            "Ich danke Ihnen herzlich für die schöne Feier.", "I thank you warmly for the lovely celebration.",
            "Welcher Feiertag ist dir am wichtigsten?", "Which holiday is most important to you?"
        ),
        spec(
            "A2_27", "A2-27", "Sport & Fitnessverein", "Joining a club, training schedules and teamwork",
            "damit / um ... zu", "Ich trainiere, um fit zu bleiben.",
            "Use 'um ... zu' when both parts share the same subject; use 'damit' otherwise.",
            "Never write 'um ich fit zu bleiben' — drop the repeated subject.",
            Speaker.OMAR, Speaker.ALI, WordVisualKey.HOBBY_MEDIA,
            v("Verein", WordGender.DER, "club", "Ich bin Mitglied in einem Sportverein.", "I am a member of a sports club.",
              "Training", WordGender.DAS, "training", "Das Training findet zweimal pro Woche statt.", "Training takes place twice a week.",
              "Beitrag", WordGender.DER, "membership fee", "Der monatliche Beitrag ist günstig.", "The monthly fee is affordable.",
              "Team", WordGender.DAS, "team", "Wir spielen fair im Team.", "We play fairly as a team."),
            "Ich gehe joggen, damit ich nach der Arbeit abschalten kann.", "I go jogging so I can switch off after work.",
            "Wie oft trainierst du in der Woche?", "How often do you train per week?"
        ),
        spec(
            "A2_28", "A2-28", "Umwelt & Mülltrennung", "Recycling rules, energy saving and daily eco habits",
            "sollten / könnten", "Wir sollten weniger Plastik verwenden.",
            "Use 'sollten' to give polite, constructive suggestions.",
            "Know bins: Papier (blue), Bio (brown), Gelbe Tonne (packaging), Restmüll (grey).",
            Speaker.SARA, Speaker.BRUNO, WordVisualKey.MAP_COMPASS,
            v("Energie", WordGender.DIE, "energy", "Wir sparen zu Hause viel Energie.", "We save a lot of energy at home.",
              "Plastik", WordGender.DAS, "plastic", "Ich benutze eine Stofftasche statt Plastik.", "I use a cloth bag instead of plastic.",
              "Umwelt", WordGender.DIE, "environment", "Das schützt unsere Umwelt.", "That protects our environment.",
              "Flasche", WordGender.DIE, "bottle", "Pfandflaschen gibt man im Supermarkt zurück.", "Deposit bottles are returned at the supermarket."),
            "Ich fahre mit dem Fahrrad, um die Umwelt zu schützen.", "I ride a bike to protect the environment.",
            "Was machst du jeden Tag zum Umweltschutz?", "What do you do every day to protect the environment?"
        ),
        spec(
            "A2_29", "A2-29", "Auto, Führerschein & Werkstatt", "Car checks, parking rules and garage conversations",
            "lassen (Service)", "Ich lasse mein Auto in der Werkstatt prüfen.",
            "Use 'lassen + Infinitiv' when someone else performs a service for you.",
            "Say 'Ich lasse die Reifen wechseln' — not 'Ich wechsle' if a mechanic does it.",
            Speaker.OMAR, Speaker.HERR_WEBER, WordVisualKey.TRAIN_TRAVEL,
            v("Werkstatt", WordGender.DIE, "garage/workshop", "Das Auto steht heute in der Werkstatt.", "The car is at the garage today.",
              "Reifen", WordGender.DER, "tire", "Im Herbst wechseln wir auf Winterreifen.", "In autumn we switch to winter tires.",
              "Parkplatz", WordGender.DER, "parking spot", "Auf diesem Parkplatz darf man zwei Stunden parken.", "You may park in this parking spot for two hours.",
              "Führerschein", WordGender.DER, "driver's license", "Ich brauche einen gültigen Führerschein.", "I need a valid driver's license."),
            "Ich muss mein Auto nächste Woche reparieren lassen.", "I have to get my car repaired next week.",
            "Wie lange dauert die Reparatur ungefähr?", "Roughly how long does the repair take?"
        ),
        spec(
            "A2_30", "A2-30", "Familie & Kinderbetreuung", "School, kindergarten, schedules and parenting talks",
            "Possessivartikel Dativ", "Ich helfe meinem Sohn bei den Hausaufgaben.",
            "Dativ possessives add -m (mein/dein/sein) for masculine/neuter, -r for feminine.",
            "Check endings: meinem Kind, meiner Tochter, meinen Kindern.",
            Speaker.LENA, Speaker.SARA, WordVisualKey.HOME_KEY,
            v("Schule", WordGender.DIE, "school", "Die Schule beginnt um acht Uhr.", "School starts at eight o'clock.",
              "Eltern", WordGender.NONE, "parents", "Die Eltern sprechen mit der Lehrerin.", "The parents speak with the teacher.",
              "Hausaufgabe", WordGender.DIE, "homework", "Wir machen die Hausaufgaben gemeinsam.", "We do the homework together.",
              "Kindergarten", WordGender.DER, "kindergarten", "Der Kindergarten schließt um vier.", "The kindergarten closes at four."),
            "Ich bringe meine Tochter jeden Morgen in die Schule.", "I bring my daughter to school every morning.",
            "Wer holt die Kinder heute ab?", "Who is picking up the kids today?"
        ),
        spec(
            "A2_31", "A2-31", "Erinnerungen & Lebensgeschichte", "Sharing personal milestones and comparing past vs now",
            "früher vs heute", "Früher habe ich in Lahore gewohnt, heute lebe ich in Berlin.",
            "Pair 'früher' with past tenses and 'heute/jetzt' with present tense.",
            "Use 'als' (+ verb at end) for one-time past events: 'Als ich zehn war...'.",
            Speaker.ALI, Speaker.SARA, WordVisualKey.SOFA_EVENING,
            v("Kindheit", WordGender.DIE, "childhood", "Meine Kindheit war sehr lebendig.", "My childhood was very lively.",
              "Erinnerung", WordGender.DIE, "memory", "Das ist eine wunderschöne Erinnerung.", "That is a wonderful memory.",
              "Heimatstadt", WordGender.DIE, "hometown", "Ich vermisse manchmal meine Heimatstadt.", "I sometimes miss my hometown.",
              "Schritt", WordGender.DER, "step", "Der Umzug war ein großer Schritt.", "The move was a big step."),
            "Als ich nach Deutschland kam, sprach ich kaum Deutsch.", "When I came to Germany, I barely spoke German.",
            "Was hat sich in den letzten Jahren verändert?", "What has changed in the last few years?"
        ),
        spec(
            "A2_32", "A2-32", "Goethe/telc A2 Modelltest 1", "Listening & Reading timed exam strategies",
            "A2 Prüfungstraining • Hören & Lesen", "Schlüsselwörter zuerst markieren",
            "Underline names, numbers and negation words (nicht, kein, nie) before listening.",
            "In Part 2 announcements, listen carefully for changed platforms or times.",
            Speaker.SARA, Speaker.HERR_WEBER, WordVisualKey.BOOK_QUESTION,
            v("Durchsage", WordGender.DIE, "announcement", "Achten Sie auf die Durchsage am Bahnhof.", "Pay attention to the announcement at the station.",
              "Anzeige", WordGender.DIE, "ad/listing", "Lesen Sie beide Anzeigen genau.", "Read both ads carefully.",
              "Fehler", WordGender.DER, "mistake", "Prüfen Sie Ihre Antworten auf Fehler.", "Check your answers for mistakes.",
              "Punktzahl", WordGender.DIE, "score", "Für das Bestehen braucht man 60 Prozent.", "To pass you need 60 percent."),
            "Ich markiere zuerst die wichtigsten Wörter in der Frage.", "I first underline the most important words in the question.",
            "Wie viel Zeit bleibt für den Leseteil?", "How much time remains for the reading part?",
            isMockExamCheckpoint = true
        ),
        spec(
            "A2_33", "A2-33", "Goethe/telc A2 Modelltest 2", "Writing SMS & formal emails with all required points",
            "A2 Prüfungstraining • Schreiben", "Anrede + 3 Inhaltspunkte + Gruß",
            "Write 30–40 words per email; cover every bullet point cleanly.",
            "Never forget the greeting and closing line — examiners award points for them.",
            Speaker.LENA, Speaker.SARA, WordVisualKey.WORK_EMAIL,
            v("Anrede", WordGender.DIE, "salutation", "Wählen Sie die passende Anrede.", "Choose the appropriate salutation.",
              "Grund", WordGender.DER, "reason", "Nennen Sie den Grund für Ihre Absage.", "Give the reason for your cancellation.",
              "Vorschlag", WordGender.DER, "suggestion", "Machen Sie einen neuen Terminvorschlag.", "Suggest a new appointment time.",
              "Unterschrift", WordGender.DIE, "sign-off", "Beenden Sie den Brief höflich.", "End the letter politely."),
            "Leider kann ich am Freitag nicht kommen, weil ich arbeiten muss.", "Unfortunately I cannot come on Friday because I must work.",
            "Wann passt Ihnen der neue Termin?", "When does the new appointment suit you?",
            isMockExamCheckpoint = true
        ),
        spec(
            "A2_34", "A2-34", "Goethe/telc A2 Modelltest 3", "Final A2 Speaking mock checkpoint unlocking B1",
            "A2 Abschluss • Sprechen & Gesamt", "Gemeinsam planen & reagieren",
            "Use 'Wie wäre es mit...?', 'Gute Idee!' and 'Lieber...' to keep dialogue natural.",
            "Always react to your partner's suggestion before adding your own.",
            Speaker.ALI, Speaker.HERR_WEBER, WordVisualKey.PUNCTUAL_WATCH,
            v("Abschluss", WordGender.DER, "completion", "Heute feiern wir den A2 Abschluss!", "Today we celebrate completing A2!",
              "Dialog", WordGender.DER, "dialogue", "Führen Sie den Dialog flüssig fort.", "Continue the dialogue smoothly.",
              "Lösung", WordGender.DIE, "solution", "Wir finden zusammen eine gute Lösung.", "We find a good solution together.",
              "Fortschritt", WordGender.DER, "progress", "Dein Fortschritt ist beeindruckend!", "Your progress is impressive!"),
            "Wie wäre es, wenn wir uns am Samstag um drei treffen?", "How about if we meet on Saturday at three?",
            "Passt dir dieser Vorschlag für unseren Ausflug?", "Does this suggestion work for our trip?",
            isMockExamCheckpoint = true
        )
    )

    private fun v(
        g0: String, a0: WordGender, e0: String, x0d: String, x0e: String,
        g1: String, a1: WordGender, e1: String, x1d: String, x1e: String,
        g2: String, a2: WordGender, e2: String, x2d: String, x2e: String,
        g3: String, a3: WordGender, e3: String, x3d: String, x3e: String
    ) = listOf(
        AnkommoVocabEntry(g0, a0, e0, x0d, x0e),
        AnkommoVocabEntry(g1, a1, e1, x1d, x1e),
        AnkommoVocabEntry(g2, a2, e2, x2d, x2e),
        AnkommoVocabEntry(g3, a3, e3, x3d, x3e)
    )

    private fun spec(
        id: String, code: String, titleDe: String, subtitleEn: String, grammar: String,
        formula: String, ruleEn: String, mistakeEn: String,
        speaker: Speaker, partner: Speaker, visual: WordVisualKey,
        vocab: List<AnkommoVocabEntry>, keyDe: String, keyEn: String, qDe: String, qEn: String,
        isMockExamCheckpoint: Boolean = false
    ) = AnkommoTopicSpec(
        id = id, code = code, level = CefrLevel.A2, titleGerman = titleDe,
        subtitleEnglish = subtitleEn, grammarFocus = grammar,
        estimatedMinutes = if (isMockExamCheckpoint) 50 else 35,
        grammarFormula = formula, grammarRuleEnglish = ruleEn, grammarMistakeEnglish = mistakeEn,
        speaker = speaker, partnerSpeaker = partner, visualKey = visual, vocab = vocab,
        keySentenceDe = keyDe, keySentenceEn = keyEn, questionDe = qDe, questionEn = qEn,
        isMockExamCheckpoint = isMockExamCheckpoint
    )
}
