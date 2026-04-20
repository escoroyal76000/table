 let arrProblems = [
            ["Crowdstrike", 2024, "$5.48",  "faulty update to security softwoare"],

            ["facebook", 2020, "$90m",   "misconfiguration witch caused the downtime"],

            ["citibank", 2020, "$90m",   "mistaken transfer of funds"],

            ["twitter", 2022, "$150m",   "data breach"],

            ["google", 2023, "$100m",   "misconfiguration of cloud storage"]
        ];
        

        for (let i=0; i<arrProblems.length; i++){

             let tr = document.createElement("tr");

        for (let j=0; j<arrProblems[i].length; j++){

             let td = document.createElement("td");

            td.textContent = arrProblems[i][j];

            tr.appendChild(td);

        }

             document.getElementById("tblData").appendChild(tr);

          

        }
