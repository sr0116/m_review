
  // 전역 변수로  counter 0
  // 10 ** 3
  let  counter = 0;
  //주석
  // function callLocal(n, cb) {
  //   const add = 10 ** n;
  //   counter += add;
  //   console.log(`[local] 10^${n} = ${add} -> counter : ${counter}`);
  //   if(cb) cb();
  // }
  //
  // function callAsync(n, cb) {
  //   const add = 10 ** n;
  //   const delay = Math.floor(Math.random() * 1000); // 0~999 사이의 난수
  //
  //   setTimeout(() => {
  //     counter += add;
  //     console.log(`[async] 10^${n} = ${add} -> counter : ${counter}, delay : ${delay}ms`);
  //     if(cb) cb();
  //     } , delay);
  //
  // }
//
  function callLocal(n) {
    return new Promise((resolve) => {
      const add = 10 ** n;
      counter += add;
      console.log(`[local] 10^${n} = ${add} -> counter : ${counter}`);
      resolve();
    });
  }
  function callAsync(n) {
  return new Promise(resolve => {

  const add = 10 ** n;
  const delay = Math.floor(Math.random() * 1000); // 0~999 사이의 난수

  setTimeout(() => {
  counter += add;
  console.log(`[async] 10^${n} = ${add} -> counter : ${counter}, delay : ${delay}ms`);
  resolve();
} , delay);
});
}
  // 호출
  // callAsync(0)
  //   .then(() => callAsync(1))
  //   .then(() => callAsync(2))
  //   .then(() => callAsync(3))
  //   .then(() => callAsync(4))
  //   .then(() => callLocal(5))
  //   .then(() => callLocal(6))
  //   .then(() => callLocal(7))
  //   .then(() => callLocal(8))
  //   .then(() => callLocal(9))
  //   .then(() => console.log("마지막"));

  // callAsync(0 ,() => {
  //   callAsync(1, () => {
  //     callAsync(2, () => {
  //       callAsync(3, () => {
  //         callAsync(4, () => {
  //           callLocal(5, () => {
  //             callLocal(6, () => {
  //               callLocal(7, () =>{
  //                 callLocal(8, () => {
  //                   callLocal(9, () => {
  //                     console.log("마지막")
  //                   })
  //                 })
  //               })
  //             })
  //           })
  //         })
  //       })
  //     })
  //   });
  // });
// 프로세스 순서 보장 목적

  // promise 미래의 값이 성공 혹은 실패 될 것이라는 약속된  결과를 표현
  // const promise = new Promise((resolve, reject) => {
  //   //if (성공) 하면 resolve (결과);
  //   // else reject (에러);
  // });
  // status 상태
  // pending : 대기중 상태
  // fullfilled : 성공 (resolve가 호출된 상태)
  // rejected : 실패(reject가 호출된 상태)

  // promise
  //   .then(result => {/* 성공시*/})
  //   .catch(e => reject(e)/*실패시*/)
  //   .finally(() => /*무조건*/)
  //
  //   [].sort((a) => {});

  function asyncTask() {
  return new Promise((resolve) => {
  setTimeout(() => {resolve("완료")}, 500);
});
}
  // //
  // const result = asyncTask();
  //       result
  //         .then(msg => {
  //           console.log(msg)
  //         })
  //         .catch(err => {
  //           console.log(err)
  //         });
  //
  // //Thenable function (then이 가능한 함수)
  // asyncTask().then(console.log).catch(console.log);
  //
  // //장점
  // //
  // Promise.race()

  // $.ajax({
  //   success : (data) => {
  //     $.ajax({
  //       success : (data) => {
  //
  //       }
  //     })
  //   }
  // })
  // $.ajax({
  //   success : (data) => {},
  //   error: (error) => {},
  //   finally : (data) => {}
  //   })
  //   .done((data) => {
  //   })
  //   .fail(error => {
  //   })
  //   .always((data) => {
  //   })
  //   .done((data) => {
  //   })

  // 신문법 async, await
  // async	함수를 Promise처럼 만들어줌
  // await	Promise가 끝날 때까지 기다림
  // 조건	await는 async 함수 안에서만 사용 가능

  // async function run() {
  //   callAsync(0); //await  생략하면 따로 , 있으면 순서대로(이것이 비동기 처리의 순서고정)
  //   await  callAsync(1);
  //   await  callAsync(2);
  //   await  callAsync(3);
  //   await  callAsync(4);
  //   await  callLocal(5);
  //   await  callLocal(6);
  //   await  callLocal(7);
  //   await  callLocal(8);
  //   console.log("마지막 직전 , await 이후");
  //   await  callLocal(9);
  //   console.log("마지막, await 이후");
  // }
  // run();
  // function  fetchWithCallback(url = "", callback) {
  //   fetch(url)
  //     .then(response => response.json())
  //     .then(data => {
  //       console.log("콜백 결과", url)
  //       console.log(data)
  //       if(callback) callback();
  //     })
  // }
  function  fetchReplies(bno) {
  return  fetch(`../replies/board/${bno}`)
  .then(response => response.json())
  .then(data => {
  console.log("콜백 결과", bno)
  console.log(data)
})
}
  // fetchReplies(1)
  //   .then(() => fetchReplies(2))
  //   .then(() => fetchReplies(3))
  //   .then(() => console.log('Promise Call 적용'))

  // 순차방식
  (async () => { //async 생략시 바로 오류 await는 독립적으로 사용 못함
  await fetchReplies(1);
  await fetchReplies(2);
  await fetchReplies(3);
  console.log('IIFE + Await Call 적용')
})(); // IIFE


  //비순차 방식
  // fetchWithCallback("../replies/board/1", () =>
  //   fetchWithCallback("../replies/board/2", () =>
  //     fetchWithCallback("../replies/board/3" , () => console.log("콜백 결과"))
  //   )
  // );



