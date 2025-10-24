const URL = "http://localhost:8080/api/todos";


async function fetchTodos(){
    try{
        const response = await fetch(URL);
        const todos = await response.json();

        renderTodos(todos)
    } catch(error){
        showError("Ocurrio un error al momento de cargar los datos", error);
    }
}

    function renderTodos(todos){
        const Todolist = document.getElementById('todoList');
        Todolist.innerHTML = '';

        todos.forEach(todo => {
            const li = document.createElement('li');
            li.innerHTML =   `
            <span class="${todo.done ? 'line-through' : ''}">${todo.title}</span>
            <div>
                <button onclick="toggleTodo(${todo.id})" class="bg-yellow-500 text-white p-1 rounded mr-2">Toggle</button>
                <button onclick="deleteTodo(${todo.id})" class="bg-red-500 text-white p-1 rounded">Delete</button>
            </div>
            `;
            Todolist.appendChild(li);
        });
    }


    async function postTodo() {
            const title = document.getElementById("todoTitle").value;
            try{
                const res = await fetch(URL,{
                   method:'POST',
                   headers: {'Content-type': 'application/json'},
                   body: JSON.stringify({title})
                });

                if(!res.ok){
                    const error = await res.json();
                    throw new Error("Hubo un error en el estatus de la peteción post en JS", error.error)
                }

                document.getElementById('todoTitle').value = '';
                fetchTodos();

            } catch(error){
                showError("Hubo un error tipo catch en la funcion 'postTodo algo salio mal", error);
            }
    }


    async function toggleTodo(id){
        try{
            const res =  await fetch(`${URL}/${id}/toggle`, { method: 'PUT' });
            if(!res.ok){
                const error = await res.json();
                throw new Error(error.error);
            }
            fetchTodos();
        }catch(error){
            showError("Hubo un error tipo catch en 'toogleTodo' :(", error);
        }
}

    async function deleteTodo(id) {
    try{
        const res = await fetch(`${URL}/${id}`, {method: 'DELETE'})
        if(!res.ok){
            const error = await res.json();
            throw new Error(error.error);
        }
        fetchTodos();
    }catch(error){
        showError("Hubo un error tipo catch en el metodo delete Todo", error)
    }
}

function showError(message) {
    const errorDiv = document.getElementById('errorMessage');
    errorDiv.textContent = message;
    errorDiv.classList.remove('hidden');
    setTimeout(() => errorDiv.classList.add('hidden'), 3000);
}

document.getElementById('addTodo').addEventListener('click', postTodo);
fetchTodos();