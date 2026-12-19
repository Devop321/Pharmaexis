package com.example.data

object LocalMedicineDatabase {

    // 50 curated real generic & brand medicines in Section A
    val sectionADrugs: List<MedicineData> by lazy {
        SectionADrugsPart1.drugs + SectionADrugsPart2.drugs
    }

    // Complete A-Z catalog: 26 alphabets × 50 real medicines = 1,300 drugs
    val localizedMedicineData: List<MedicineData> by lazy {
        ('A'..'Z').flatMap { ch -> getMedicinesForLetter(ch.toString()) }
    }

    // Retrieve the 50 real medicines for any selected letter A to Z
    fun getMedicinesForLetter(letter: String): List<MedicineData> {
        return when (letter.uppercase()) {
            "A" -> sectionADrugs
            "B" -> DrugsBToD.bDrugs
            "C" -> DrugsBToD.cDrugs
            "D" -> DrugsBToD.dDrugs
            "E" -> DrugsEToG.eDrugs
            "F" -> DrugsEToG.fDrugs
            "G" -> DrugsEToG.gDrugs
            "H" -> DrugsHToJ.hDrugs
            "I" -> DrugsHToJ.iDrugs
            "J" -> DrugsHToJ.jDrugs
            "K" -> DrugsKToM.kDrugs
            "L" -> DrugsKToM.lDrugs
            "M" -> DrugsKToM.mDrugs
            "N" -> DrugsNToP.nDrugs
            "O" -> DrugsNToP.oDrugs
            "P" -> DrugsNToP.pDrugs
            "Q" -> DrugsQToS.qDrugs
            "R" -> DrugsQToS.rDrugs
            "S" -> DrugsQToS.sDrugs
            "T" -> DrugsTToV.tDrugs
            "U" -> DrugsTToV.uDrugs
            "V" -> DrugsTToV.vDrugs
            "W" -> DrugsWToZ.wDrugs
            "X" -> DrugsWToZ.xDrugs
            "Y" -> DrugsWToZ.yDrugs
            "Z" -> DrugsWToZ.zDrugs
            else -> sectionADrugs
        }
    }
}
