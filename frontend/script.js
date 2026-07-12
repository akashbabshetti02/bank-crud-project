const BASE_URL="http://localhost:8080/bank";

function createAccount(){
    const account={
        
       name:document.getElementById("name").value,
       email:document.getElementById("email").value,
       balance:document.getElementById("balance").value

    };

    fetch(BASE_URL,{
        method:"POST",
        headers:{
            "Content-Type":
            "application/json"
        },
        body:JSON.stringify(account)
  })
  .then(response=>response.json())
  .then(data=>{
    alert("Account Created");
     console.log(data);
  });
}


function getAllAccounts(){
    fetch(BASE_URL)
    .then(response=>response.json())
    .then(data=>{
     let output="";
     data.forEach(acc=> {
        output +=`
        <p>
        ${acc.id} -
        ${acc.name} -
        ${acc.email} 
        $
     {acc.balance}
     </p>
        `
         });
      document.getElementById("accounts").innerHTML=output;
    });
}

function getAccountById(){
    const id=document.getElementById("searchId").value;
    fetch(`${BASE_URL}/${id}`)
    .then(response=>response.json())
    .then(data=>{
        document.getElementById("accounts").innerHTML=
        `<h3>Account Details</h3>
         <p>Id : ${data.id}</p>
         <p>Name:${data.name}</p>
         <p>Email:${data.email}</p>
         <p>Balance:${data.balance}</p>
        `;

    })
}
function updateAccount(){
    const id=document.getElementById("updateId").value;
    const account={
        name:document.getElementById("updateName").value,
        email:document.getElementById("updateEmail").value,
        balance:document.getElementById("updateBalance").value};
    fetch(`${BASE_URL}/${id}`,{
        method:"PUT",
        headers:{"Content-Type":
        "application/json"
    },
    body:
    JSON.stringify(account)
})
.then(response=>response.json())
.then(data=>{alert("Account Updated");
console.log(data);
});
}

function deleteAccount(){
    const id=document.getElementById("deleteId").value;
    fetch(`${BASE_URL}/${id}`,{
        method:"DELETE"
    })

    .then(responce=>{
        if(!responce.ok){
            throw new Error("User not found")
        }
        alert("Account Deleted");
    })
    .catch((error)=>{
        alert(error.message)
       
        
        
});
}

