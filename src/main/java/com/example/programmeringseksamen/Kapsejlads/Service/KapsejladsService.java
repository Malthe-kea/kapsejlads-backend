package com.example.programmeringseksamen.Kapsejlads.Service;

import com.example.programmeringseksamen.Kapsejlads.Models.Kapsejlads;
import com.example.programmeringseksamen.Kapsejlads.Repository.IKapsejladsRepository;
import com.example.programmeringseksamen.Sejlbåde.Enum.SejlbaadType;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;

@Service
public class KapsejladsService {

    private final IKapsejladsRepository kapsejladsRepository;

    public KapsejladsService(IKapsejladsRepository kapsejladsRepository) {
        this.kapsejladsRepository = kapsejladsRepository;
    }

    public void createSeasonKapsejladser(int year) {

        LocalDate start = LocalDate.of(year, 5, 1);
        LocalDate end = LocalDate.of(year, 10, 1);

        LocalDate date = start;
        while (date.getDayOfWeek() != DayOfWeek.WEDNESDAY) {
            date = date.plusDays(1);
        }

        while (!date.isAfter(end)) {

            for (SejlbaadType type : SejlbaadType.values()) {
                Kapsejlads kapsejlads = new Kapsejlads();

                kapsejlads.setDate(date);
                kapsejlads.setBaadType(type);

                // ✅ VIGTIGT
                kapsejlads.setName(
                        "Onsdag " + date + " - " + type
                );

                kapsejladsRepository.save(kapsejlads);
            }

            date = date.plusWeeks(1);
        }
    }

}
