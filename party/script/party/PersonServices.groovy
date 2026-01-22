import org.moqui.context.ExecutionContext

Map createPerson() {
    ExecutionContext ec = context.ec
    if (!context.partyId) {
        ec.message.addError("partyId is required")
        return [created: false, message: "partyId is required"]
    }
    if (!context.firstName) {
        ec.message.addError("firstName is required")
        return [created: false, message: "firstName is required"]
    }
    if (!context.lastName) {
        ec.message.addError("lastName is required")
        return [created: false, message: "lastName is required"]
    }
    def party = ec.entity.find("party.Party").condition("partyId", context.partyId).one()
    if (!party) {
        ec.message.addError("No Party found for partyId: ${context.partyId}")
        return [created: false, message: "No Party found for partyId: ${context.partyId}"]
    }
    def existingPerson = ec.entity.find("party.Person").condition("partyId", context.partyId).one()
    if (existingPerson) {
        ec.message.addError("Person already exists for partyId: ${context.partyId}")
        return [created: false, message: "Person already exists for partyId: ${context.partyId}"]
    }
    def person = ec.entity.makeValue("party.Person")
    person.setFields(context, true, null, null)
    person.create()
    return [created: true, partyId: context.partyId, message: "Person ${context.firstName} ${context.lastName} created"]
}

Map createPartyGroup() {
    ExecutionContext ec = context.ec
    if (!context.partyId) {
        ec.message.addError("partyId is required")
        return [created: false, message: "partyId is required"]
    }
    if (!context.groupName) {
        ec.message.addError("groupName is required")
        return [created: false, message: "groupName is required"]
    }
    def party = ec.entity.find("party.Party").condition("partyId", context.partyId).one()
    if (!party) {
        ec.message.addError("No Party found for partyId: ${context.partyId}")
        return [created: false, message: "No Party found for partyId: ${context.partyId}"]
    }
    def existingGroup = ec.entity.find("party.PartyGroup").condition("partyId", context.partyId).one()
    if (existingGroup) {
        ec.message.addError("Party Group already exists for partyId: ${context.partyId}")
        return [created: false, message: "Party Group already exists for partyId: ${context.partyId}"]
    }
    def group = ec.entity.makeValue("party.PartyGroup")
    group.setFields(context, true, null, null)
    group.create()
    return [created: true, partyId: context.partyId, message: "Party Group ${context.groupName} created"]
}

return [
    createPerson: this.&createPerson,
    createPartyGroup: this.&createPartyGroup
]
