class Transformers {

    def toLowerCase(input: String): String = {
        input.toLowerCase()
    }

    def toBeginningDateID(mainEntityID: String, dateID: String): String = {
        mainEntityID + "-" + dateID + "-beginningDate"
    }

    def toEndDateID(mainEntityID: String, dateID: String): String = {
        mainEntityID + "-" + dateID + "-endDate"
    }

    def removeSquareBrackets(input: String): String = {
        input.replaceFirst("\\[", "").reverse.replaceFirst("\\]", "").reverse
    }

    def removeCBPrefix(value: String): String = {
        value.replaceFirst("ehri_cb-", "")
    }

    def combinedPathInstitutionLocation(institutionID: String, index: String): String = {
        institutionID + "/locations/" + (index.toInt + 1)
    }

    def combinedPathInstitutionAddress(institutionID: String, index: String): String = {
        institutionID + "/addresses/" + (index.toInt + 1)
    }

    def combinedPathInstitutionCoordinates(institutionID: String): String = {
        institutionID + "/coordinates/1"
    }

    def combinedPathInstitutionMandates(institutionID: String): String = {
        institutionID + "/mandates/1"
    }

    def combinedPathHoldingAcquisition(holdingID: String): String = {
        holdingID + "/acquisitions/1"
    }

    def combinedPathHoldingAlternateIDs(holdingID: String, index: String): String = {
        holdingID + "/alternateIDs/" + (index.toInt + 1)
    }

    def combinedPathPersonLegalStatus(historicalAgentID: String): String = {
        historicalAgentID + "/legalStatuses/1"
    }

    def combinedPathPersonOccupation(historicalAgentID: String): String = {
        historicalAgentID + "/occupations/1"
    }

    def combinedPathPersonFunction(historicalAgentID: String, index: String): String = {
        historicalAgentID + "/functions/" + (index.toInt + 1)
    }

    def combinedPathPersonMandate(historicalAgentID: String, index: String): String = {
        historicalAgentID + "/mandates/" + (index.toInt + 1)
    }

    // These take an agent's global id, e.g. ehri_cb-000001: its path comes from its set, see vocabularyPath
    def combinedPathHistoricalAgentLegalStatus(globalId: String): String = {
        s"${vocabularyPath(globalId)}/legalStatuses/1"
    }

    def combinedPathHistoricalAgentOccupation(globalId: String): String = {
        s"${vocabularyPath(globalId)}/occupations/1"
    }

    def combinedPathHistoricalAgentFunction(globalId: String, index: String): String = {
        s"${vocabularyPath(globalId)}/functions/${(index.toInt + 1)}"
    }

    def combinedPathHistoricalAgentMandate(globalId: String, index: String): String = {
        s"${vocabularyPath(globalId)}/mandates/${(index.toInt + 1)}"
    }

    def recordOrRecordSet(levelOfDescription: String, itemCount: Int): String = {
        if(levelOfDescription == "item" && itemCount == 0) "Record" else "RecordSet"
    }

    def combinedPathOtherNamesCbs(globalId: String, name: String): String = {
        vocabularyPath(globalId) + "/otherNames/" + name
    }

    def combinedPathParallelNamesCbs(globalId: String, name: String): String = {
        vocabularyPath(globalId) + "/parallelNames/" + name
    }

    def getRecordSetType(levelOfDescription: String): String = {
        if(levelOfDescription == "fonds") "Fonds"
        else if(levelOfDescription == "series") "Series"
        else if(levelOfDescription == "collection") "Collection"
        else if(levelOfDescription == "file") "File"
        else ""
    }

    def getEHRIDefinedRecordSetType(levelOfDescription: String): String = {
        if(levelOfDescription == "subfonds") "Subfonds"
        else if(levelOfDescription == "subseries") "Subseries"
        else if(levelOfDescription == "recordgrp") "RecordGroup"
        else if(levelOfDescription == "subgrp") "Subgroup"
        else if(levelOfDescription == "subcollection") "Subcollection"
        else if(levelOfDescription == "item") "Item"
        else if(levelOfDescription == "otherlevel") "OtherLevel"
        else ""
    }

    def generateVocabUri(vocabularyId: String, itemId: String): String = {
        s"$vocabularyId/$itemId"
    }

    // The path of an agent or concept from its global id, e.g. ehri-pers/000001 for ehri_pers-000001.
    // The path comes from the set, never from the type of entity, so that it doesn't change if the type does
    def vocabularyPath(id: String): String = {
        if(id.contains("-")) {
            val Array(set, identifier) = id.split("-", 2)
            val path = set.replace('_', '-')
            s"$path/$identifier"
        } else id
    }
}