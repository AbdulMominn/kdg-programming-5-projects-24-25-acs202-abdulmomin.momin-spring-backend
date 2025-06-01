


const searchResultsSection = document.getElementById('searchResultsSection')
const searchTermInput = document.getElementById('searchTerm')
const tableBody = document.getElementsByTagName('tbody')[0]
const searchForm = document.getElementById('searchForm')

async function searchActors() {
    const response = await fetch(`/api/actors-info/search?search=${searchTermInput.value}`)
    if (response.status === 200) {
        tableBody.innerHTML = ''
        /**
         * @type {[{actorid:number, name:string, nationality:string}]}
         */
        const actors = await response.json()
        for (const actor of actors) {
            tableBody.innerHTML += `
                        <tr>
                            <td>${actor.name}</td>
                            <td>${actor.nationality}</td>
<!--&lt;!&ndash;                            <td><a href="/actorDetails/?id=${actor.actorid}">Details</a></td>&ndash;&gt;  lazing loading problem idk how to fix that-->
                        </tr>`
        }

        searchResultsSection.style.display = 'block'
    } else {
        searchResultsSection.style.display = 'none'
    }
}

function searchTextEntered() {
    if (searchTermInput.value.length > 0) {
        searchActors()
    } else {
        searchResultsSection.style.display = 'none'
    }
}



searchTermInput.addEventListener('input', searchTextEntered)
searchForm.addEventListener('submit', e => e.preventDefault())

