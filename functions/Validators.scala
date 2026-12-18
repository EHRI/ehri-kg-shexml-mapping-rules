class Validators {
    
    def nonEmpty(str: String): Boolean = {
        str.nonEmpty
    }

    def empty(str: String): Boolean = {
        str.isEmpty
    }

    def isFamily(cbType: String): Boolean = {
        cbType == "family"
    }

    def isCB(cbType: String): Boolean = {
        !isFamily(cbType)
    }

    // Whether an agent, by its global id, is in the families set, which has its own path
    def inFamiliesSet(globalId: String): Boolean = {
        globalId.startsWith("ehri_fm-")
    }

    def notInFamiliesSet(globalId: String): Boolean = {
        !inFamiliesSet(globalId)
    }

    def isURL(input: String): Boolean = {
        try {
            // For the moment this allows to parse the output
            val processedInput = input.replaceFirst("\\[", "").reverse.replaceFirst("\\]", "").reverse
            new java.net.URL(processedInput).toURI()
            true
        } catch {
            case e: java.net.MalformedURLException => false
            case ue: java.net.URISyntaxException => false
            case _ => false
        }
    }

    def nonURL(input: String): Boolean = {
        !isURL(input)
    }

    def areSourceAndTargetDifferentAndIsSubjectInstitution(sourceId: String, targetId: String, sourceType: String): Boolean = {
        sourceId != targetId && sourceType == "Repository"
    }

    def areSourceAndTargetDifferentAndIsSubjectDocumentaryUnit(sourceId: String, targetId: String, sourceType: String): Boolean = {
        sourceId != targetId && sourceType == "DocumentaryUnit"
    }

    def isDocumentaryUnit(theType: String): Boolean = {
        theType == "DocumentaryUnit"
    }

    def isInstitution(theType: String): Boolean = {
        theType == "Repository"
    }

    def hasCBPrefix(value: String): Boolean = {
        value.startsWith("ehri_cb-")
    }
    
    def nonEmptyTwo(id: String, attribute: String): Boolean = {
        id.nonEmpty && attribute.nonEmpty
    }

     def isRecordSetTypeDefinedInRiC(levelOfDescription: String): Boolean = {
        levelOfDescription == "fonds" ||
        levelOfDescription == "series" ||
        levelOfDescription == "collection" ||
        levelOfDescription == "file" 
    }

    def isRecordSetTypeDefinedInEHRI(levelOfDescription: String): Boolean = {
        levelOfDescription == "subfonds" ||
        levelOfDescription == "subseries" ||
        levelOfDescription == "recordgrp" ||
        levelOfDescription == "subgrp" ||
        levelOfDescription == "subcollection" ||
        levelOfDescription == "item" ||
        levelOfDescription == "otherlevel"
    }

    def greaterThanZero(value: String): Boolean = value.toFloat > 0

    // Whether an access point's item is in the KG: only agents and concepts in EHRI's own authority sets and
    // vocabularies, e.g. ehri_pers or ehri_terms, are
    def isEhriAgent(itemType: String, id: String): Boolean = {
        itemType == "HistoricalAgent" && id.startsWith("ehri_")
    }

    def isEhriAgentOrConcept(itemType: String, id: String): Boolean = {
        (itemType == "HistoricalAgent" || itemType == "CvocConcept") && id.startsWith("ehri_")
    }
}