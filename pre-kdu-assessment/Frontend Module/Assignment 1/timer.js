let defaultMinutes = 25;
let timeLeft = 60 * defaultMinutes;
let timerInterval = null;
let sessionsCount = 0;

const minutesTen = document.getElementById("minutes-ten");
const minutesOne= document.getElementById("minutes-one");
const secondsTen = document.getElementById("seconds-ten");
const secondsOne = document.getElementById("seconds-one");
const sessions = document.getElementById("sessions");

const startBtn = document.getElementById("startBtn");
const pauseBtn = document.getElementById("pauseBtn");
const resetBtn = document.getElementById("resetBtn");
const setTimerBtn = document.getElementById("setTimerBtn");
const customMinutesInput = document.getElementById("customMinutes");

function updateTimer() 
{
    const minsTen = (Math.floor((timeLeft / 60) / 10));
    const minsOne = (Math.floor((timeLeft / 60))) % 10;
    const secsTen = Math.floor((timeLeft % 60)/10);
    const secsOne = (timeLeft % 60) % 10;

    minutesTen.textContent = String(minsTen)
    minutesOne.textContent = String(minsOne)
    secondsTen.textContent = String(secsTen)
    secondsOne.textContent = String(secsOne)
}

function startTimer()
{
    if(timerInterval !== null) return;

    timerInterval = setInterval(() => {
        timeLeft--;

        if (timeLeft <= 0) 
        {
            updateTimer();
            clearInterval(timerInterval);
            timerInterval = null;
            alert("Session Complete!");
            sessionsCount++;
            sessions.textContent = sessionsCount;
            timeLeft = defaultMinutes * 60;
        }

        updateTimer();
    }, 1000);

}

function pauseTimer()
{
    clearInterval(timerInterval);
    timerInterval = null;
}

function resetTimer()
{
    pauseTimer();
    timeLeft = 60 * defaultMinutes;
    updateTimer();
}

function setTimer()
{
    const minutes = Number(customMinutesInput.value);

    if (!minutes || minutes < 1 || minutes > 60) 
    {
        alert("Please enter a number between 1 and 60");
        return;
    }

    defaultMinutes = minutes;
    resetTimer();
}

document.querySelectorAll("button").forEach(btn => {
    btn.addEventListener("click", () => {
        btn.classList.remove("ripple");
        void btn.offsetWidth; // force reflow
        btn.classList.add("ripple");
    });
});

startBtn.addEventListener("click", startTimer);
pauseBtn.addEventListener("click", pauseTimer);
resetBtn.addEventListener("click", resetTimer);
setTimerBtn.addEventListener("click", setTimer);

updateTimer();