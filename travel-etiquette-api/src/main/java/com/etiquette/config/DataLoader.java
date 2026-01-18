package com.etiquette.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.etiquette.model.Country;
import com.etiquette.model.EtiquetteTip;
import com.etiquette.model.EtiquetteTip.Category;
import com.etiquette.repository.CountryRepository;
import com.etiquette.repository.EtiquetteTipRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
            CountryRepository countryRepository,
            EtiquetteTipRepository etiquetteTipRepository
    ) {
        return args -> {

            // =======================
            // COUNTRIES
            // =======================

            Country india = buildCountry(
                    "India", "IN", "New Delhi", "INR", "Hindi", "Asia",
                    "Country in South Asia"
            );

            Country japan = buildCountry(
                    "Japan", "JP", "Tokyo", "JPY", "Japanese", "Asia",
                    "Island nation in East Asia"
            );

            Country usa = buildCountry(
                    "United States", "US", "Washington D.C.", "USD", "English", "North America",
                    "Country in North America"
            );

            Country germany = buildCountry(
                    "Germany", "DE", "Berlin", "EUR", "German", "Europe",
                    "Country in Central Europe"
            );

            Country france = buildCountry(
                    "France", "FR", "Paris", "EUR", "French", "Europe",
                    "Country in Western Europe"
            );

            Country uae = buildCountry(
                    "United Arab Emirates", "AE", "Abu Dhabi", "AED", "Arabic", "Middle East",
                    "Country in the Middle East"
            );

            Country thailand = buildCountry(
                    "Thailand", "TH", "Bangkok", "THB", "Thai", "Asia",
                    "Country in Southeast Asia"
            );

            Country china = buildCountry(
                    "China", "CN", "Beijing", "CNY", "Mandarin", "Asia",
                    "Country in East Asia"
            );

            countryRepository.saveAll(
                    List.of(india, japan, usa, germany, france, uae, thailand, china)
            );

            // =======================
            // ETIQUETTE TIPS
            // =======================

            etiquetteTipRepository.saveAll(List.of(

                // 🇮🇳 INDIA
                buildTip(india, Category.GREETING,
                        "Greeting elders",
                        "Elders are greeted with respect in India.",
                        "Use polite language or Namaste",
                        "Do not ignore elders",
                        2
                ),
                buildTip(india, Category.LAWS_RULES,
                        "Drug laws",
                        "Possession of illegal drugs can lead to severe punishment.",
                        "Follow local laws strictly",
                        "Do not carry prohibited substances",
                        5
                ),

                // 🇯🇵 JAPAN
                buildTip(japan, Category.GESTURES,
                        "Pointing gesture",
                        "Pointing directly at people is considered rude.",
                        "Use open hand gestures",
                        "Do not point with finger",
                        3
                ),
                buildTip(japan, Category.SAFETY_WARNING,
                        "Earthquake preparedness",
                        "Japan is prone to earthquakes.",
                        "Follow evacuation instructions",
                        "Do not panic",
                        5
                ),

                // 🇺🇸 USA
                buildTip(usa, Category.GREETING,
                        "Personal space",
                        "People value personal space in public.",
                        "Maintain comfortable distance",
                        "Do not stand too close",
                        2
                ),
                buildTip(usa, Category.SAFETY_WARNING,
                        "Emergency compliance",
                        "Emergency alerts must be followed strictly.",
                        "Follow official instructions",
                        "Do not ignore alerts",
                        4
                ),

                // 🇩🇪 GERMANY
                buildTip(germany, Category.GREETING,
                        "Punctuality",
                        "Being late is considered disrespectful.",
                        "Arrive on time",
                        "Do not be late",
                        3
                ),
                buildTip(germany, Category.LAWS_RULES,
                        "Public conduct laws",
                        "Certain gestures and symbols are legally restricted.",
                        "Respect public laws",
                        "Do not use banned symbols",
                        4
                ),

                // 🇫🇷 FRANCE
                buildTip(france, Category.GREETING,
                        "Polite greetings",
                        "Greeting with 'Bonjour' is considered polite.",
                        "Say Bonjour before conversations",
                        "Do not skip greetings",
                        2
                ),

                // 🇦🇪 UAE
                buildTip(uae, Category.LAWS_RULES,
                        "Public dress code",
                        "Modest dressing is expected in public places.",
                        "Dress conservatively",
                        "Avoid revealing clothing",
                        4
                ),

                // 🇹🇭 THAILAND
                buildTip(thailand, Category.GESTURES,
                        "Respect for head",
                        "The head is considered sacred.",
                        "Be respectful",
                        "Do not touch someone's head",
                        3
                ),

                // 🇨🇳 CHINA
                buildTip(china, Category.LAWS_RULES,
                        "Public regulations",
                        "Strict regulations apply in public spaces.",
                        "Follow official rules",
                        "Do not violate regulations",
                        4
                )
            ));
        };
    }

    // =======================
    // HELPER METHODS
    // =======================

    private Country buildCountry(
            String name,
            String code,
            String capital,
            String currency,
            String language,
            String continent,
            String description
    ) {
        Country c = new Country();
        c.setName(name);
        c.setCode(code);
        c.setCapital(capital);
        c.setCurrency(currency);
        c.setLanguage(language);
        c.setContinent(continent);
        c.setDescription(description);
        return c;
    }

    private EtiquetteTip buildTip(
            Country country,
            Category category,
            String title,
            String description,
            String doTips,
            String dontTips,
            int severity
    ) {
        EtiquetteTip tip = new EtiquetteTip();
        tip.setCountry(country);
        tip.setCategory(category);
        tip.setTitle(title);
        tip.setDescription(description);
        tip.setDoTips(doTips);
        tip.setDontTips(dontTips);
        tip.setSeverity(severity);
        return tip;
    }
}
