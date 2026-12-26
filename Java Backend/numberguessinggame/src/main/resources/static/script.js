
const guessInput = document.getElementById("guessInput");
const guessButton = document.getElementById("guessButton");
const restartButton = document.getElementById("restartButton");

const message = document.getElementById("message");
const attemptsDisplay = document.getElementById("attempts");

// Send guess to Java backend
async function checkGuess() {

    const guess = Number(guessInput.value);

    if (!guessInput.value || guess < 1 || guess > 100) {
        message.textContent = "Enter a number between 1 and 100";
        return;
    }

    try {
        const response = await fetch("/api/game/guess", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ guess: guess })
        });

        const data = await response.json();

        message.textContent = data.message;
        attemptsDisplay.textContent = data.attempts;

        if (data.won) {
            guessButton.disabled = true;
        }

    } catch (error) {
        message.textContent = "Unable to connect to server!";
        console.error(error);
    }
}

// Restart game through Java backend
async function restartGame() {

    try {
        const response = await fetch("/api/game/restart", {
            method: "POST"
        });

        const data = await response.json();

        message.textContent = data.message;
        attemptsDisplay.textContent = data.attempts;

        guessInput.value = "";
        guessButton.disabled = false;

    } catch (error) {
        message.textContent = "Unable to restart game!";
        console.error(error);
    }
}

// Button events
guessButton.addEventListener("click", checkGuess);
restartButton.addEventListener("click", restartGame);
